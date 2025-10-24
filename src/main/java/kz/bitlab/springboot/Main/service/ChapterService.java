package kz.bitlab.springboot.Main.service;

import jakarta.transaction.Transactional;
import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public interface ChapterService {

    List<ChapterDTO> getChapters();

    ChapterDTO getChapterById(Long id);

    ChapterDTO addChapter(ChapterDTO chapterDTO);

    ChapterDTO updateChapter(Long id, ChapterDTO chapterDTO);

    void deleteChapter(Long id);
}
