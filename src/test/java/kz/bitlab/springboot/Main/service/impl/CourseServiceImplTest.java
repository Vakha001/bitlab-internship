package kz.bitlab.springboot.Main.service.impl;

import kz.bitlab.springboot.Main.dtos.CourseDTO;
import kz.bitlab.springboot.Main.entity.Course;
import kz.bitlab.springboot.Main.mapper.CourseMapper;
import kz.bitlab.springboot.Main.repositories.CourseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseMapper courseMapper;

    @InjectMocks
    private CourseServiceImpl courseService;

    private Course course;
    private CourseDTO courseDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        course = new Course();
        course.setId(1L);
        course.setName("Java Basics");

        courseDTO = new CourseDTO();
        courseDTO.setId(1L);
        courseDTO.setName("Java Basics DTO");
    }

    @Test
    void getCourses_ShouldReturnList() {
        when(courseRepository.findAll()).thenReturn(List.of(course));
        when(courseMapper.toDtoList(anyList())).thenReturn(List.of(courseDTO));

        List<CourseDTO> result = courseService.getCourses();

        assertEquals(1, result.size());
        verify(courseRepository).findAll();
    }

    @Test
    void getCourseById_ShouldReturnCourse() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(courseMapper.toDto(course)).thenReturn(courseDTO);

        CourseDTO result = courseService.getCourseById(1L);

        assertEquals("Java Basics DTO", result.getName());
    }

    @Test
    void addCourse_ShouldSaveAndReturnDto() {
        when(courseMapper.toEntity(courseDTO)).thenReturn(course);
        when(courseRepository.save(course)).thenReturn(course);
        when(courseMapper.toDto(course)).thenReturn(courseDTO);

        CourseDTO result = courseService.addCourse(courseDTO);

        assertNotNull(result);
        verify(courseRepository).save(course);
    }

    @Test
    void updateCourse_WhenExists_ShouldUpdate() {
        when(courseRepository.existsById(1L)).thenReturn(true);
        when(courseMapper.toEntity(courseDTO)).thenReturn(course);
        when(courseRepository.save(course)).thenReturn(course);
        when(courseMapper.toDto(course)).thenReturn(courseDTO);

        CourseDTO result = courseService.updateCourse(1L, courseDTO);

        assertEquals(1L, result.getId());
    }

    @Test
    void deleteCourse_WhenExists_ShouldDelete() {
        when(courseRepository.existsById(1L)).thenReturn(true);

        courseService.deleteCourse(1L);

        verify(courseRepository).deleteById(1L);
    }

    @Test
    void deleteCourse_WhenNotExists_ShouldThrow() {
        when(courseRepository.existsById(1L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> courseService.deleteCourse(1L));
    }
}
