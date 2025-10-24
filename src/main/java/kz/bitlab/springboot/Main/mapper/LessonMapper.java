package kz.bitlab.springboot.Main.mapper;

import kz.bitlab.springboot.Main.dtos.LessonDTO;
import kz.bitlab.springboot.Main.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LessonMapper {

    @Mapping(target = "createdAt", dateFormat = "yyyy-MM-dd HH:mm:ss")
    @Mapping(target = "updatedAt", dateFormat = "yyyy-MM-dd HH:mm:ss")
    LessonDTO toDto(Lesson lesson);

    @Mapping(target = "createdAt", dateFormat = "yyyy-MM-dd HH:mm:ss")
    @Mapping(target = "updatedAt", dateFormat = "yyyy-MM-dd HH:mm:ss")
    Lesson toEntity(LessonDTO lessonDTO);

    List<LessonDTO> toDtoList(List<Lesson> lessons);

}
