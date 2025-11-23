package peaksoft.repoImpl.repoService;

import org.springframework.stereotype.Repository;
import peaksoft.entyty.Lesson;

import java.util.List;
@Repository
public interface LessonsRepo {
    void save(Lesson lesson);

    void delete(Long id);

    void update(Lesson lesson, Long id);

    List<Lesson> findAll();

    Lesson findById(Long id);
}
