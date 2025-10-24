package kz.bitlab.springboot.Main.service.impl;

import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import kz.bitlab.springboot.Main.entity.Chapter;
import kz.bitlab.springboot.Main.mapper.ChapterMapper;
import kz.bitlab.springboot.Main.repositories.ChapterRepository;
import kz.bitlab.springboot.Main.service.ChapterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChapterImpl implements ChapterService {

    private final ChapterRepository chapterRepository;
    private final ChapterMapper chapterMapper;

    @Override
    public List<ChapterDTO> getChapters() {
        return chapterMapper.toDtoList(chapterRepository.findAll());
    }

    @Override
    public ChapterDTO getChapterById(Long id) {
        return chapterRepository.findById(id)
                .map(chapterMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Глава с ID " + id + " не найдена"));
    }

    @Override
    public ChapterDTO addChapter(ChapterDTO chapterDTO) {
        Chapter chapter = chapterMapper.toEntity(chapterDTO);
        Chapter savedChapter = chapterRepository.save(chapter);
        return chapterMapper.toDto(savedChapter);
    }

    @Override
    public ChapterDTO updateChapter(Long id, ChapterDTO chapterDTO) {
        if (!chapterRepository.existsById(id)) {
            throw new IllegalArgumentException("Глава с ID " + id + " не найдена для обновления");
        }
        chapterDTO.setId(id);
        Chapter updatedChapter = chapterRepository.save(chapterMapper.toEntity(chapterDTO));
        return chapterMapper.toDto(updatedChapter);
    }

    @Override
    public void deleteChapter(Long id) {
        if (!chapterRepository.existsById(id)) {
            throw new IllegalArgumentException("Глава с ID " + id + " не найдена для удаления");
        }
        chapterRepository.deleteById(id);
    }
}
