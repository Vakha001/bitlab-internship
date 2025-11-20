package kz.bitlab.springboot.Main.dtos;


import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreateDto {

    private String email;
    private String username;
    private String firstName;
    private String lastName;
    private String password;

}
