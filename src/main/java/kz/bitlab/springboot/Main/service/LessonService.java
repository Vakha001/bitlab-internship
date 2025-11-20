package kz.bitlab.springboot.Main.service;



import kz.bitlab.springboot.Main.dtos.LessonDTO;

import java.util.List;


public interface LessonService {

    List<LessonDTO> getLessons();

    LessonDTO getLessonById(Long id);

    LessonDTO addLesson(LessonDTO lessonDTO);

    LessonDTO updateLesson(Long id, LessonDTO lessonDTO);

    void deleteLesson(Long id);

}
