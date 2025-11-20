package kz.bitlab.springboot.Main.controller;


import kz.bitlab.springboot.Main.utils.UserUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api")
@RequiredArgsConstructor
public class itemController {

    @GetMapping(value = "/home")
    @PreAuthorize("isAuthenticated()")
    public String homePage(){
        return "This is home and here is " + UserUtils.getCurrentUserName();
    }

    @GetMapping(value = "/about")
    @PreAuthorize("hasRole('ROLE_USER')")
    public String aboutPage(){
        return "This is about "  + UserUtils.getCurrentUserFirstName() + " - " + UserUtils.getCurrentUserLastName();
    }

    @GetMapping(value = "/admin")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String adminPage(){
        return "This is admin" + UserUtils.getCurrentUsernameEmail();
    }

}
