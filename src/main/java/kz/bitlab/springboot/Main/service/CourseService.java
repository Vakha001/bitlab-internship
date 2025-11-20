package kz.bitlab.springboot.Main.service;



import kz.bitlab.springboot.Main.dtos.CourseDTO;


import java.util.List;


public interface CourseService {

    List<CourseDTO> getCourses();

    CourseDTO getCourseById(Long id);

    CourseDTO addCourse(CourseDTO courseDTO);

    CourseDTO updateCourse(Long id, CourseDTO courseDTO);

    void deleteCourse(Long id);
}
