package kz.bitlab.springboot.Main.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

@Slf4j
public final class UserUtils {

    public static Jwt getCurrentUserName(){
       Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

       if(authentication instanceof JwtAuthenticationToken) {
           return ((JwtAuthenticationToken) authentication).getToken();
       }

       log.warn(("Couldn't extract username from Authentication"));
       return null;
    }

    public static String getCurrentUsername(){
        Jwt jwt = getCurrentUserName();

        if(jwt != null) {
            return jwt.getClaimAsString("preferred_username");
        }
        return null;
    }

    public static String getCurrentUserFirstName(){
        Jwt jwt = getCurrentUserName();

        if(jwt != null) {
            return jwt.getClaimAsString("given_name");
        }
        return null;
    }
    public static String getCurrentUserLastName(){
        Jwt jwt = getCurrentUserName();

        if(jwt != null) {
            return jwt.getClaimAsString("family_name");
        }
        return null;
    }

    public static String getCurrentUsernameEmail(){
        Jwt jwt = getCurrentUserName();

        if(jwt != null) {
            return jwt.getClaimAsString("email");
        }
        return null;
    }

    public static boolean hasRole(String role){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication != null && authentication.getAuthorities() != null){
            return authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
        }
        return false;
    }





}
