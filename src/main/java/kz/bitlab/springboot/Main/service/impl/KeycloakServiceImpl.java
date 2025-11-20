package kz.bitlab.springboot.Main.service.impl;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import kz.bitlab.springboot.Main.dtos.*;
import kz.bitlab.springboot.Main.service.KeycloakService;

import kz.bitlab.springboot.Main.utils.UserUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class KeycloakServiceImpl implements KeycloakService {

    private final Keycloak keycloak;
    private final RestTemplate restTemplate;

    @org.springframework.beans.factory.annotation.Value("${keycloak.url}")
    private String keycloakUrl;

    @org.springframework.beans.factory.annotation.Value("${keycloak.realm}")
    private String realm;

    @org.springframework.beans.factory.annotation.Value("${keycloak.client}")
    private String client;

    @Value("${keycloak.client-secret}")
    private String clientSecret;

    public UserRepresentation createUser(UserCreateDto user) {

        UserRepresentation newUser = new UserRepresentation();
        newUser.setEmail(user.getEmail());
        newUser.setEmailVerified(true);
        newUser.setUsername(user.getUsername());
        newUser.setFirstName(user.getFirstName());
        newUser.setLastName(user.getLastName());
        newUser.setEnabled(true);

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(user.getPassword());
        credential.setTemporary(false);

        newUser.setCredentials(List.of(credential));

        Response response = keycloak
                .realm(realm)
                .users()
                .create(newUser);

           if(response.getStatus() != HttpStatus.CREATED.value()){ // 201 status
            log.error("Error on creating user: ");
            throw new RuntimeException("Failed on creat user!");
        }


        List<UserRepresentation> searchUsers = keycloak.realm(realm).users().search(user.getUsername());
        return searchUsers.get(0);

    }

    public String signIn(UserSignInDTO userSignInDTO) {

        String tokenEndpoint = keycloakUrl + "/realms/" + realm + "/protocol/openid-connect/token";

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("grant_type", "password");
        formData.add("client_id", client);
        formData.add("client_secret", clientSecret);
        formData.add("username", userSignInDTO.getUsername());
        formData.add("password", userSignInDTO.getPassword());

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/x-www-form-urlencoded");


        ResponseEntity<Map> response = restTemplate.postForEntity(tokenEndpoint, new HttpEntity<>(formData, headers), Map.class);

        Map <String,Object> responseBody = response.getBody();

        if(!response.getStatusCode().is2xxSuccessful() || response.getBody()== null){
            log.error("Error on sign in!");
            throw new RuntimeException("Error on sign in!");
        }

        log.error("All right");
        return (String) response.getBody().get("access_token") + "\n\n" + response.getBody().get("refresh_token");

    }




    public void changePassword(String username, String newPassword) {

        List<UserRepresentation> users = keycloak
                .realm(realm)
                .users()
                .search(username);

        if(users.isEmpty()) {
            log.error("Error on change password!");
            throw new RuntimeException("User not found with username: " + username);

        }

        UserRepresentation userRepresentation = users.get(0);

        CredentialRepresentation credentialRepresentation = new CredentialRepresentation();

        credentialRepresentation.setType(CredentialRepresentation.PASSWORD);
        credentialRepresentation.setValue(newPassword);
        credentialRepresentation.setTemporary(false);

        keycloak
                .realm(realm)
                .users()
                .get(userRepresentation.getId())
                .resetPassword(credentialRepresentation);

        log.info("Change password!");

    }

    @Override
    public void updateUser(UserUpdateDTO userUpdateDTO) {
        String username = UserUtils.getCurrentUsername();
        UserRepresentation user = findUserByUsername(username);


        if (userUpdateDTO.getEmail() != null) {
            user.setEmail(userUpdateDTO.getEmail());
        }
        if (userUpdateDTO.getFirstName() != null) {
            user.setFirstName(userUpdateDTO.getFirstName());
        }
        if (userUpdateDTO.getLastName() != null) {
            user.setLastName(userUpdateDTO.getLastName());
        }

        keycloak.realm(realm).users().get(user.getId()).update(user);
        log.info("User updated successfully: {}", username);

    }


    @Override
    public UserRepresentation findUserByUsername(String username) {

        List<UserRepresentation> foundUsers = keycloak.realm(realm)
                .users()
                .search(username);

        Optional<UserRepresentation> user = foundUsers.stream()
                .filter(u -> username.equalsIgnoreCase(u.getUsername()))
                .findFirst();

        if (user.isEmpty()) {
            log.info("User '{}' not found", username);
            return null;
        }
        return user.get();
    }

    @Override
    public GetTokensDto refreshToken(RefreshTokenDTO refreshToken) {

        String request = keycloakUrl + "/realms/" + realm + "/protocol/openid-connect/token";
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("grant_type", "refresh_token");
        formData.add("client_id", client);
        formData.add("client_secret", clientSecret);
        formData.add("refresh_token", refreshToken.getRefreshToken());

        return getAccessAndRefreshTokens(request, formData);
    }

    private GetTokensDto getAccessAndRefreshTokens(String request, MultiValueMap<String, String> formData) {

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/x-www-form-urlencoded");
        ResponseEntity<Map> response = restTemplate.postForEntity(
                request,
                new HttpEntity<>(formData, headers),
                Map.class);

        Map<String, Object> responseBody = response.getBody();



        if (!response.getStatusCode().is2xxSuccessful() || responseBody == null) {
            log.error("Error on login");
            throw new RuntimeException("Failed authentication");
        }


        String accessToken = (String) responseBody.get("access_token");
        String refreshToken = (String) responseBody.get("refresh_token");

        log.info("Get Tokens");
        return new GetTokensDto(accessToken, refreshToken);
    }


    @Override
    public void assignRoles(String username, Set<String> roles) {
        UserRepresentation user = findUserByUsername(username);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + username + " not found");
        }

        List<RoleRepresentation> roleReps = roles.stream()
                .map(this::findRoleByName)
                .collect(Collectors.toList());

        if (roleReps.isEmpty()) {
            log.warn("No valid roles found to assign to user {}", username);
            return;
        }

        keycloak.realm(realm)
                .users()
                .get(user.getId())
                .roles()
                .realmLevel()
                .add(roleReps);

        log.info("Roles {} assigned to user {}", roles, username);
    }


    private RoleRepresentation findRoleByName(String roleName) {
        try {
            return keycloak.realm(realm).roles().get(roleName).toRepresentation();
        } catch (NotFoundException e) {
            log.error("Role '{}' not found in realm '{}'", roleName, realm);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Role " + roleName + " not found");
        }
    }



}
