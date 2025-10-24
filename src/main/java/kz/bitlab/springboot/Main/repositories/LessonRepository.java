package kz.bitlab.springboot.Main.repositories;

import kz.bitlab.springboot.Main.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
}
