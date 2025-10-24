package kz.bitlab.springboot.Main.mapper;

import kz.bitlab.springboot.Main.dtos.CourseDTO;
import kz.bitlab.springboot.Main.entity.Course;
import org.mapstruct.Mapper;


import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseDTO toDto(Course course);

    Course toEntity(CourseDTO courseDTO);

    List<CourseDTO> toDtoList(List<Course> courses);


}
