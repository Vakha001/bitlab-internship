package kz.bitlab.springboot.Main.service;

import kz.bitlab.springboot.Main.dtos.*;
import org.keycloak.representations.idm.UserRepresentation;

import java.util.Set;

public interface KeycloakService {

    UserRepresentation createUser(UserCreateDto user);

    String signIn(UserSignInDTO userSignInDTO);

    void changePassword(String username, String newPassword);

    void updateUser(UserUpdateDTO dto);

    UserRepresentation findUserByUsername(String username);

    GetTokensDto refreshToken(RefreshTokenDTO refreshToken);

    void assignRoles(String username, Set<String> roles);
}


