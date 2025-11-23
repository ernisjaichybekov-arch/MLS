package peaksoft.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.entyty.Course;
import peaksoft.repoImpl.repoService.CoursesRepo;
import peaksoft.service.CourseService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoursesServiceImpl  implements CourseService {
    private final CoursesRepo coursesRepo;


    @Override
    public void save(Course course) {
        coursesRepo.save(course);
    }
    @Override
    public void delete(Long id) {
        coursesRepo.delete(id);
    }
    @Override
    public void update(Course course, Long id) {
        coursesRepo.update(course, id);
    }
    @Override
    public List<Course> findAll() {
        return coursesRepo.findAll();
    }
    @Override
    public Course findById(Long id) {
        return coursesRepo.findById(id);
    }
}