package peaksoft.repoImpl;

import java.util.List;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import peaksoft.entyty.Lesson;
import peaksoft.repoImpl.repoService.LessonsRepo;
@Repository
@RequiredArgsConstructor
public class LessonRepoImpl implements LessonsRepo {
    private final EntityManager em;
    @Override
    public void save(Lesson lesson) {
        em.getTransaction().begin();
        em.persist(lesson);
        em.getTransaction().commit();
    }
    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        Lesson lessons = em.find(Lesson.class,id);
        em.remove(lessons);
        em.getTransaction().commit();

    }

    @Override
    public void update(Lesson lesson, Long id) {
        em.getTransaction().begin();
        Lesson editedLesson = em.find(Lesson.class, id);
        editedLesson.setTitle(lesson.getTitle());
        editedLesson.setPublisher_date(lesson.getPublisher_date());
        editedLesson.setDescription(lesson.getDescription());
        em.merge(editedLesson);
        em.getTransaction().commit();
    }

    @Override
    public List<Lesson> findAll() {
        em.getTransaction().begin();
        List<Lesson> lessons = em.createQuery("select l from Lesson l", Lesson.class).getResultList();
        em.getTransaction().commit();
        return lessons;

    }

    @Override
    public Lesson findById(Long id) {
        em.getTransaction().begin();
        Lesson lessons = em.find(Lesson.class,id);
        em.getTransaction().commit();
        return lessons;
    }
}
