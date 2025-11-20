package kz.bitlab.springboot.Main.mapper;


import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import kz.bitlab.springboot.Main.entity.Chapter;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CourseMapper.class})
public interface ChapterMapper {

    ChapterDTO toDto(Chapter chapter);

    Chapter toEntity(ChapterDTO chapterDTO);

    List<ChapterDTO> toDtoList(List<Chapter> chapters);
}
