package kz.bitlab.springboot.Main.controller;

import kz.bitlab.springboot.Main.dtos.LessonDTO;
import kz.bitlab.springboot.Main.service.LessonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LessonControllerTest {

    @Mock
    private LessonService lessonService;

    @InjectMocks
    private LessonController lessonController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllLessons_ShouldReturnList() {
        when(lessonService.getLessons()).thenReturn(List.of(new LessonDTO()));

        ResponseEntity<List<LessonDTO>> response = lessonController.getAllLessons();

        assertEquals(200, response.getStatusCodeValue());
        verify(lessonService).getLessons();
    }

    @Test
    void getLessonById_ShouldReturnOne() {
        LessonDTO dto = new LessonDTO();
        dto.setId(1L);
        when(lessonService.getLessonById(1L)).thenReturn(dto);

        ResponseEntity<LessonDTO> response = lessonController.getLessonById(1L);

        assertEquals(1L, response.getBody().getId());
    }

    @Test
    void addLesson_ShouldReturnSavedDto() {
        LessonDTO dto = new LessonDTO();
        when(lessonService.addLesson(dto)).thenReturn(dto);

        ResponseEntity<LessonDTO> response = lessonController.addLesson(dto);

        assertNotNull(response.getBody());
        verify(lessonService).addLesson(dto);
    }

    @Test
    void updateLesson_ShouldReturnUpdated() {
        LessonDTO dto = new LessonDTO();
        when(lessonService.updateLesson(1L, dto)).thenReturn(dto);

        ResponseEntity<LessonDTO> response = lessonController.updateLesson(1L, dto);

        assertEquals(200, response.getStatusCodeValue());
        verify(lessonService).updateLesson(1L, dto);
    }

    @Test
    void deleteLesson_ShouldReturnNoContent() {
        ResponseEntity<Void> response = lessonController.deleteLesson(1L);

        assertEquals(204, response.getStatusCodeValue());
        verify(lessonService).deleteLesson(1L);
    }
}
