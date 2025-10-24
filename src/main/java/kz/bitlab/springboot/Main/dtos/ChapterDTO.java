package kz.bitlab.springboot.Main.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChapterDTO {

    private Long id;
    private String name;
    private String description;
    private int chapterOrder;
    private CourseDTO course;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
