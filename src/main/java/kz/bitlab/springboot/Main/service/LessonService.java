package kz.bitlab.springboot.Main.service;


import jakarta.transaction.Transactional;
import kz.bitlab.springboot.Main.dtos.LessonDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public interface LessonService {

    List<LessonDTO> getLessons();

    LessonDTO getLessonById(Long id);

    LessonDTO addLesson(LessonDTO lessonDTO);

    LessonDTO updateLesson(Long id, LessonDTO lessonDTO);

    void deleteLesson(Long id);

}
