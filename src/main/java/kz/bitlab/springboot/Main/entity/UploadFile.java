package kz.bitlab.springboot.Main.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_attachments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadFile extends BaseEntity {


    @Column(name = "name")
    private String name;

    @Column(name = "url")
    private String url;

    @Column(name = "mime_type")
    private String mimeType;

    @Column(name = "file_size")
    private Long fileSize;

    @ManyToOne(fetch = FetchType.EAGER)
    private Lesson lesson;
}
