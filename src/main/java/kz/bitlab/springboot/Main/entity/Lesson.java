package kz.bitlab.springboot.Main.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_lessons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lesson extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String description;

    private String content;

    @Column(nullable = false)
    private int lessonOrder;

    @ManyToOne(fetch = FetchType.EAGER)
    private Chapter chapter;
}
