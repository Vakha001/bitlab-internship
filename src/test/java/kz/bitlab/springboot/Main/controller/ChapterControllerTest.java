package kz.bitlab.springboot.Main.controller;

import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import kz.bitlab.springboot.Main.service.ChapterService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ChapterControllerTest {

    @Mock
    private ChapterService chapterService;

    @InjectMocks
    private ChapterController chapterController;

    ChapterControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllChapters_ShouldReturnList() {
        when(chapterService.getChapters()).thenReturn(List.of(new ChapterDTO()));

        ResponseEntity<List<ChapterDTO>> response = chapterController.getAllChapters();

        assertEquals(200, response.getStatusCodeValue());
        verify(chapterService).getChapters();
    }

    @Test
    void getChapterById_ShouldReturnOne() {
        ChapterDTO dto = new ChapterDTO();
        dto.setId(1L);
        when(chapterService.getChapterById(1L)).thenReturn(dto);

        ResponseEntity<ChapterDTO> response = chapterController.getChapterById(1L);

        assertEquals(1L, response.getBody().getId());
    }

    @Test
    void addChapter_ShouldReturnSavedDto() {
        ChapterDTO dto = new ChapterDTO();
        when(chapterService.addChapter(dto)).thenReturn(dto);

        ResponseEntity<ChapterDTO> response = chapterController.addChapter(dto);

        assertNotNull(response.getBody());
        verify(chapterService).addChapter(dto);
    }

    @Test
    void updateChapter_ShouldReturnUpdated() {
        ChapterDTO dto = new ChapterDTO();
        when(chapterService.updateChapter(1L, dto)).thenReturn(dto);

        ResponseEntity<ChapterDTO> response = chapterController.updateChapter(1L, dto);

        assertEquals(200, response.getStatusCodeValue());
        verify(chapterService).updateChapter(1L, dto);
    }

    @Test
    void deleteChapter_ShouldReturnNoContent() {
        ResponseEntity<Void> response = chapterController.deleteChapter(1L);

        assertEquals(204, response.getStatusCodeValue());
        verify(chapterService).deleteChapter(1L);
    }
}
