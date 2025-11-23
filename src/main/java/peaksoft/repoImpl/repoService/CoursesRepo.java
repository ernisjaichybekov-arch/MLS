package peaksoft.repoImpl.repoService;

import org.springframework.stereotype.Repository;
import peaksoft.entyty.Course;

import java.util.List;
@Repository
public interface CoursesRepo {
    void save(Course course);

    void delete(Long id);

    void update(Course course, Long id);

    List<Course> findAll();

    Course findById(Long id);
}
