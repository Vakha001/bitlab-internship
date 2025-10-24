package kz.bitlab.springboot.Main.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "t_chapters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Chapter extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private int chapterOrder;

   @ManyToOne(fetch = FetchType.EAGER)
    private Course course;
}
