package peaksoft.service;

import org.springframework.stereotype.Service;
import peaksoft.entyty.Lesson;

import java.util.List;
@Service
public interface lessonService {
    void save(Lesson lesson);

    void delete(Long id);

    void update(Lesson lesson, Long id);

    List<Lesson> findAll();

    Lesson findById(Long id);
}
