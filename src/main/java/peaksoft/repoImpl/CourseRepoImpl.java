package peaksoft.repoImpl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import peaksoft.entyty.Course;
import peaksoft.repoImpl.repoService.CoursesRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class CourseRepoImpl implements CoursesRepo {
    private final EntityManager em;

    @Override
    public void save(Course course) {
        em.getTransaction().begin();
        em.persist(course);
        em.getTransaction().commit();
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        Course course = em.find(Course.class, id);
        em.remove(course);
        em.getTransaction().commit();

    }

    @Override
    public void update(Course course, Long id) {
        em.getTransaction().begin();
        Course editedCourses = em.find(Course.class, id);
        editedCourses.setTitle(course.getTitle());
        editedCourses.setStartDate(course.getStartDate());
        editedCourses.setDescription(course.getDescription());
        em.merge(editedCourses);
        em.getTransaction().commit();

    }

    @Override
    public List<Course> findAll() {
        em.getTransaction().begin();
        List<Course> courses = em.createQuery("select l from Course l", Course.class).getResultList();
        em.getTransaction().commit();
        return courses;
    }

    @Override
    public Course findById(Long id) {
        em.getTransaction().begin();
        Course courses = em.find(Course.class, id);
        em.getTransaction().commit();
        return courses;
    }
}