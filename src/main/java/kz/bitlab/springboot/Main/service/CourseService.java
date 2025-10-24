package kz.bitlab.springboot.Main.service;


import jakarta.transaction.Transactional;
import kz.bitlab.springboot.Main.dtos.CourseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public interface CourseService {

    List<CourseDTO> getCourses();

    CourseDTO getCourseById(Long id);

    CourseDTO addCourse(CourseDTO courseDTO);

    CourseDTO updateCourse(Long id, CourseDTO courseDTO);

    void deleteCourse(Long id);
}
