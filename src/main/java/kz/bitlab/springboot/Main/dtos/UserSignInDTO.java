package kz.bitlab.springboot.Main.dtos;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserSignInDTO {

    private String username;
    private String password;

}
