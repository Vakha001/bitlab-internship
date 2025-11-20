package kz.bitlab.springboot.Main.controller;


import kz.bitlab.springboot.Main.dtos.*;
import kz.bitlab.springboot.Main.service.KeycloakService;
import kz.bitlab.springboot.Main.utils.UserUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@Slf4j
@RestController
@RequestMapping(value = "/user")
public class UserController {

    private final KeycloakService keycloakService;

    public UserController(KeycloakService keycloakService) {

        this.keycloakService = keycloakService;
    }

    @PostMapping(value = "/create")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<?> createUser(@RequestBody UserCreateDto userCreateDto) {
        return ResponseEntity.ok(keycloakService.createUser(userCreateDto));
    }

    @PostMapping(value = "/sign-in")
    public String signIn(@RequestBody UserSignInDTO userSignInDTO) {
        return keycloakService.signIn(userSignInDTO);

    }

    @PostMapping(value = "/assign-roles")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<?> assignRoles(@RequestBody AssignRolesDTO assignRolesDTO) {
        log.info("Admin assigning roles {} to user {}", assignRolesDTO.getRoles(), assignRolesDTO.getUsername());

        keycloakService.assignRoles(assignRolesDTO.getUsername(), assignRolesDTO.getRoles());
        return ResponseEntity.ok("Roles assigned successfully");
    }


    @PostMapping(value = "/change-password")
    @PreAuthorize("isAuthenticated()")

    public ResponseEntity<String> changePassword(@RequestBody UserChangePasswordDTO userChangePasswordDTO) {

        String currentUserName = UserUtils.getCurrentUsername();

        if (currentUserName == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Couldn't Identify User");
        }

        try {
            keycloakService.changePassword(currentUserName, userChangePasswordDTO.getNewPassword());
            return ResponseEntity.ok("Changed Password");

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error on changing password");
        }
    }


    @PostMapping(value = "/update")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<String> updateUser(@RequestBody UserUpdateDTO userUpdateDto) {
        keycloakService.updateUser(userUpdateDto);
        return ResponseEntity.ok("Updated User");
    }


    @PostMapping("/refresh-token")
    public GetTokensDto refreshToken( @RequestBody RefreshTokenDTO refreshToken) {
        log.info("Refreshing Token");
        return keycloakService.refreshToken(refreshToken);
    }

}