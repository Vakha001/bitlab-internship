package kz.bitlab.springboot.Main.controller;

import kz.bitlab.springboot.Main.dtos.ChapterDTO;
import kz.bitlab.springboot.Main.service.ChapterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chapters")
@RequiredArgsConstructor
@Slf4j
public class ChapterController {

    private final ChapterService chapterService;

    @GetMapping
    public ResponseEntity<List<ChapterDTO>> getAllChapters() {
        log.info("Fetching all chapters");
        return ResponseEntity.ok(chapterService.getChapters());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChapterDTO> getChapterById(@PathVariable Long id) {
        log.info("Fetching chapter with ID {}", id);
        return ResponseEntity.ok(chapterService.getChapterById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ChapterDTO> addChapter(@RequestBody ChapterDTO chapterDTO) {
        log.info("Creating new chapter");
        log.debug("Chapter data: {}", chapterDTO);
        return ResponseEntity.ok(chapterService.addChapter(chapterDTO));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ChapterDTO> updateChapter(@PathVariable Long id, @RequestBody ChapterDTO chapterDTO) {
        log.info("Updating chapter with ID {}", id);
        log.debug("Updated data: {}", chapterDTO);
        return ResponseEntity.ok(chapterService.updateChapter(id, chapterDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteChapter(@PathVariable Long id) {
        log.info("Deleting chapter with ID {}", id);
        chapterService.deleteChapter(id);
        return ResponseEntity.noContent().build();
    }
}
