package kz.bitlab.springboot.Main.service.impl;

import kz.bitlab.springboot.Main.dtos.CourseDTO;
import kz.bitlab.springboot.Main.entity.Course;
import kz.bitlab.springboot.Main.mapper.CourseMapper;
import kz.bitlab.springboot.Main.repositories.CourseRepository;
import kz.bitlab.springboot.Main.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public List<CourseDTO> getCourses() {
        return courseMapper.toDtoList(courseRepository.findAll());
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        return courseRepository.findById(id)
                .map(courseMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Курс с ID " + id + " не найден"));
    }

    @Override
    public CourseDTO addCourse(CourseDTO courseDTO) {
        Course course = courseMapper.toEntity(courseDTO);
        Course savedCourse = courseRepository.save(course);
//        log.info("Курс сохранен {}", savedCourse);
        return courseMapper.toDto(savedCourse);
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        if (!courseRepository.existsById(id)) {
            throw new IllegalArgumentException("Курс с ID " + id + " не найден для обновления");
        }
        courseDTO.setId(id);
        Course updatedCourse = courseRepository.save(courseMapper.toEntity(courseDTO));
        return courseMapper.toDto(updatedCourse);
    }

    @Override
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new IllegalArgumentException("Курс с ID " + id + " не найден для удаления");
        }
        courseRepository.deleteById(id);
    }
}
