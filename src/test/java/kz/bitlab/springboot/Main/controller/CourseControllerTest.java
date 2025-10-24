package kz.bitlab.springboot.Main.controller;

import kz.bitlab.springboot.Main.dtos.CourseDTO;
import kz.bitlab.springboot.Main.service.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseControllerTest {

    @Mock
    private CourseService courseService;

    @InjectMocks
    private CourseController courseController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllCourses_ShouldReturnList() {
        when(courseService.getCourses()).thenReturn(List.of(new CourseDTO()));

        ResponseEntity<List<CourseDTO>> response = courseController.getAllCourses();

        assertEquals(200, response.getStatusCodeValue());
        verify(courseService).getCourses();
    }

    @Test
    void getCourseById_ShouldReturnOne() {
        CourseDTO dto = new CourseDTO();
        dto.setId(1L);
        when(courseService.getCourseById(1L)).thenReturn(dto);

        ResponseEntity<CourseDTO> response = courseController.getCourseById(1L);

        assertEquals(1L, response.getBody().getId());
    }

    @Test
    void addCourse_ShouldReturnSavedDto() {
        CourseDTO dto = new CourseDTO();
        when(courseService.addCourse(dto)).thenReturn(dto);

        ResponseEntity<CourseDTO> response = courseController.addCourse(dto);

        assertNotNull(response.getBody());
        verify(courseService).addCourse(dto);
    }

    @Test
    void updateCourse_ShouldReturnUpdated() {
        CourseDTO dto = new CourseDTO();
        when(courseService.updateCourse(1L, dto)).thenReturn(dto);

        ResponseEntity<CourseDTO> response = courseController.updateCourse(1L, dto);

        assertEquals(200, response.getStatusCodeValue());
        verify(courseService).updateCourse(1L, dto);
    }

    @Test
    void deleteCourse_ShouldReturnNoContent() {
        ResponseEntity<Void> response = courseController.deleteCourse(1L);

        assertEquals(204, response.getStatusCodeValue());
        verify(courseService).deleteCourse(1L);
    }
}
