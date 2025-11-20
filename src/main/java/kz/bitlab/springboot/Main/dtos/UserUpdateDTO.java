package kz.bitlab.springboot.Main.dtos;


import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserUpdateDTO {
    private String email;
    private String firstName;
    private String lastName;
}
