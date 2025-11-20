package kz.bitlab.springboot.Main.service.impl;

import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import kz.bitlab.springboot.Main.entity.Chapter;
import kz.bitlab.springboot.Main.mapper.ChapterMapper;
import kz.bitlab.springboot.Main.repositories.ChapterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ChapterImplTest {

    @Mock
    private ChapterRepository chapterRepository;
    @Mock
    private ChapterMapper chapterMapper;

    @InjectMocks
    private ChapterServiceImpl chapterService;

    private Chapter chapter;
    private ChapterDTO chapterDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        chapter = new Chapter();
        chapter.setId(1L);
        chapter.setName("Intro");

        chapterDTO = new ChapterDTO();
        chapterDTO.setId(1L);
        chapterDTO.setName("Intro DTO");
    }

    @Test
    void getChapters_ShouldReturnList() {
        when(chapterRepository.findAll()).thenReturn(List.of(chapter));
        when(chapterMapper.toDtoList(anyList())).thenReturn(List.of(chapterDTO));

        List<ChapterDTO> result = chapterService.getChapters();

        assertEquals(1, result.size());
        verify(chapterRepository, times(1)).findAll();
    }

    @Test
    void getChapterById_ShouldReturnChapter() {
        when(chapterRepository.findById(1L)).thenReturn(Optional.of(chapter));
        when(chapterMapper.toDto(chapter)).thenReturn(chapterDTO);

        ChapterDTO result = chapterService.getChapterById(1L);

        assertEquals("Intro DTO", result.getName());
    }

    @Test
    void addChapter_ShouldSaveAndReturnDto() {
        when(chapterMapper.toEntity(chapterDTO)).thenReturn(chapter);
        when(chapterRepository.save(chapter)).thenReturn(chapter);
        when(chapterMapper.toDto(chapter)).thenReturn(chapterDTO);

        ChapterDTO result = chapterService.addChapter(chapterDTO);

        assertNotNull(result);
        verify(chapterRepository).save(chapter);
    }

    @Test
    void updateChapter_WhenExists_ShouldUpdate() {
        when(chapterRepository.existsById(1L)).thenReturn(true);
        when(chapterMapper.toEntity(chapterDTO)).thenReturn(chapter);
        when(chapterRepository.save(chapter)).thenReturn(chapter);
        when(chapterMapper.toDto(chapter)).thenReturn(chapterDTO);

        ChapterDTO result = chapterService.updateChapter(1L, chapterDTO);

        assertEquals(1L, result.getId());
    }

    @Test
    void deleteChapter_WhenExists_ShouldDelete() {
        when(chapterRepository.existsById(1L)).thenReturn(true);

        chapterService.deleteChapter(1L);

        verify(chapterRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteChapter_WhenNotExists_ShouldThrow() {
        when(chapterRepository.existsById(1L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> chapterService.deleteChapter(1L));
    }
}
