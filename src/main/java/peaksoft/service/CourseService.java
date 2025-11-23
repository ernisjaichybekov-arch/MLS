package peaksoft.service;

import org.springframework.stereotype.Service;
import peaksoft.entyty.Course;

import java.util.List;

@Service
public interface CourseService {
    void save(Course course);

    void delete(Long id);

    void update(Course course, Long id);

    List<Course> findAll();

    Course findById(Long id);
}
