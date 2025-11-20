package kz.bitlab.springboot.Main.service.impl;

import kz.bitlab.springboot.Main.dtos.LessonDTO;
import kz.bitlab.springboot.Main.entity.Lesson;
import kz.bitlab.springboot.Main.mapper.LessonMapper;
import kz.bitlab.springboot.Main.repositories.LessonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LessonServiceImplTest {

    @Mock
    private LessonRepository lessonRepository;

    @Mock
    private LessonMapper lessonMapper;

    @InjectMocks
    private LessonServiceImpl lessonService;

    private Lesson lesson;
    private LessonDTO lessonDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        lesson = new Lesson();
        lesson.setId(1L);
        lesson.setName("Intro Lesson");

        lessonDTO = new LessonDTO();
        lessonDTO.setId(1L);
        lessonDTO.setName("Intro Lesson DTO");
    }

    @Test
    void getLessons_ShouldReturnList() {
        when(lessonRepository.findAll()).thenReturn(List.of(lesson));
        when(lessonMapper.toDtoList(anyList())).thenReturn(List.of(lessonDTO));

        List<LessonDTO> result = lessonService.getLessons();

        assertEquals(1, result.size());
        verify(lessonRepository).findAll();
    }

    @Test
    void getLessonById_ShouldReturnLesson() {
        when(lessonRepository.findById(1L)).thenReturn(Optional.of(lesson));
        when(lessonMapper.toDto(lesson)).thenReturn(lessonDTO);

        LessonDTO result = lessonService.getLessonById(1L);

        assertEquals("Intro Lesson DTO", result.getName());
    }

    @Test
    void addLesson_ShouldSaveAndReturnDto() {
        when(lessonMapper.toEntity(lessonDTO)).thenReturn(lesson);
        when(lessonRepository.save(lesson)).thenReturn(lesson);
        when(lessonMapper.toDto(lesson)).thenReturn(lessonDTO);

        LessonDTO result = lessonService.addLesson(lessonDTO);

        assertNotNull(result);
        verify(lessonRepository).save(lesson);
    }

    @Test
    void updateLesson_WhenExists_ShouldUpdate() {
        when(lessonRepository.existsById(1L)).thenReturn(true);
        when(lessonMapper.toEntity(lessonDTO)).thenReturn(lesson);
        when(lessonRepository.save(lesson)).thenReturn(lesson);
        when(lessonMapper.toDto(lesson)).thenReturn(lessonDTO);

        LessonDTO result = lessonService.updateLesson(1L, lessonDTO);

        assertEquals(1L, result.getId());
    }

    @Test
    void updateLesson_WhenNotExists_ShouldReturnNull() {
        when(lessonRepository.existsById(1L)).thenReturn(false);

        LessonDTO result = lessonService.updateLesson(1L, lessonDTO);

        assertNull(result);
    }

    @Test
    void deleteLesson_ShouldDelete() {
        lessonService.deleteLesson(1L);

        verify(lessonRepository).deleteById(1L);
    }
}
