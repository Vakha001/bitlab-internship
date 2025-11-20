package kz.bitlab.springboot.Main.controller;

import kz.bitlab.springboot.Main.dtos.LessonDTO;
import kz.bitlab.springboot.Main.service.LessonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@Slf4j
public class LessonController {

    private final LessonService lessonService;

    @GetMapping
    public ResponseEntity<List<LessonDTO>> getAllLessons() {
        log.info("Fetching all lessons");
        return ResponseEntity.ok(lessonService.getLessons());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LessonDTO> getLessonById(@PathVariable Long id) {
        log.info("Fetching lesson with ID {}", id);
        return ResponseEntity.ok(lessonService.getLessonById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LessonDTO> addLesson(@RequestBody LessonDTO lessonDTO) {
        log.info("Creating new lesson");
        log.debug("Lesson data: {}", lessonDTO);
        return ResponseEntity.ok(lessonService.addLesson(lessonDTO));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LessonDTO> updateLesson(@PathVariable Long id, @RequestBody LessonDTO lessonDTO) {
        log.info("Updating lesson with ID {}", id);
        log.debug("Updated data: {}", lessonDTO);
        return ResponseEntity.ok(lessonService.updateLesson(id, lessonDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteLesson(@PathVariable Long id) {
        log.info("Deleting lesson with ID {}", id);
        lessonService.deleteLesson(id);
        return ResponseEntity.noContent().build();
    }
}
