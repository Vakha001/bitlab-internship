package kz.bitlab.springboot.Main.dtos;


import kz.bitlab.springboot.Main.entity.Lesson;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileDTO {

    private Long id;
    private String name;
    private String url;
    private String mimeType;
    private Long fileSize;
    private Lesson lesson;
}
