package kz.bitlab.springboot.Main.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LessonDTO {

    private Long id;
    private String name;
    private String description;
    private String content;
    private int lessonOrder;
    private ChapterDTO chapter;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
