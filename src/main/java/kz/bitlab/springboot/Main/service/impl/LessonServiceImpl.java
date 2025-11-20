package kz.bitlab.springboot.Main.service.impl;


import kz.bitlab.springboot.Main.dtos.LessonDTO;
import kz.bitlab.springboot.Main.entity.Lesson;
import kz.bitlab.springboot.Main.mapper.LessonMapper;
import kz.bitlab.springboot.Main.repositories.LessonRepository;
import kz.bitlab.springboot.Main.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final LessonMapper lessonMapper;

    @Override
    public List<LessonDTO> getLessons() {
        return lessonMapper.toDtoList(lessonRepository.findAll());
    }

    @Override
    public LessonDTO getLessonById(Long id) {
        Optional<Lesson> lesson = lessonRepository.findById(id);
        return lesson.map(lessonMapper::toDto).orElse(null);
    }

    @Override
    public LessonDTO addLesson(LessonDTO lessonDTO) {
        Lesson lesson = lessonMapper.toEntity(lessonDTO);
        Lesson savedLesson = lessonRepository.save(lesson);
        return lessonMapper.toDto(savedLesson);
    }

    @Override
    public LessonDTO updateLesson(Long id, LessonDTO lessonDTO) {
        if (lessonRepository.existsById(id)) {
            lessonDTO.setId(id);
            Lesson updatedLesson = lessonRepository.save(lessonMapper.toEntity(lessonDTO));
            return lessonMapper.toDto(updatedLesson);
        }
        return null;
    }

    @Override
    public void deleteLesson(Long id) {
        lessonRepository.deleteById(id);
    }
}
