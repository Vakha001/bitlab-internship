package kz.bitlab.springboot.Main.dtos;


import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserChangePasswordDTO {

    private String newPassword;
}
