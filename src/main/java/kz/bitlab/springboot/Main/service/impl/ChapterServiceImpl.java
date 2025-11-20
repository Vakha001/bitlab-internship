package kz.bitlab.springboot.Main.service.impl;

import jakarta.transaction.Transactional;
import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import kz.bitlab.springboot.Main.entity.Chapter;
import kz.bitlab.springboot.Main.mapper.ChapterMapper;
import kz.bitlab.springboot.Main.mapper.CourseMapper;
import kz.bitlab.springboot.Main.repositories.ChapterRepository;
import kz.bitlab.springboot.Main.service.ChapterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ChapterServiceImpl implements ChapterService {

    private final ChapterRepository chapterRepository;
    private final ChapterMapper chapterMapper;
    private final CourseMapper courseMapper;

    @Override
    public List<ChapterDTO> getChapters() {
        return chapterMapper.toDtoList(chapterRepository.findAll());
    }

    @Override
    public ChapterDTO getChapterById(Long id) {
        return chapterRepository.findById(id)
                .map(chapterMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Глава с ID " + id + " не найдена"));
    }

    @Override
    public ChapterDTO addChapter(ChapterDTO chapterDTO) {
        Chapter chapter = chapterMapper.toEntity(chapterDTO);
        Chapter savedChapter = chapterRepository.save(chapter);
        return chapterMapper.toDto(savedChapter);
    }


    @Override
    public ChapterDTO updateChapter(Long id, ChapterDTO chapterDTO) {
        Chapter existingChapter = chapterRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Глава с ID " + id + " не найдена для обновления"));

        existingChapter.setName(chapterDTO.getName());
        existingChapter.setDescription(chapterDTO.getDescription());
        existingChapter.setChapterOrder(chapterDTO.getChapterOrder());
        existingChapter.setCourse(
                chapterDTO.getCourse() != null ? courseMapper.toEntity(chapterDTO.getCourse()) : null
        );

        Chapter updatedChapter = chapterRepository.save(existingChapter);
        return chapterMapper.toDto(updatedChapter);
    }

    @Override
    public void deleteChapter(Long id) {
        Chapter chapter = chapterRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Глава с ID " + id + " не найдена для удаления"));
        chapterRepository.delete(chapter);
    }
}
