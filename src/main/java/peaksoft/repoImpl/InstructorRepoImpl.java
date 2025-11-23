package peaksoft.repoImpl;

import java.util.List;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import peaksoft.entyty.Instructor;
import peaksoft.repoImpl.repoService.InstructorsRepo;
@RequiredArgsConstructor
@Repository
public class InstructorRepoImpl implements InstructorsRepo {
    private final EntityManager em;

    @Override
    public void save(Instructor instructors) {
        em.getTransaction().begin();
        em.persist(instructors);
        em.getTransaction().commit();
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        Instructor instructors = em.find(Instructor.class,id);
        em.remove(instructors);
        em.getTransaction().commit();
    }

    @Override
    public void update(Instructor instructors, Long id) {
        em.getTransaction().begin();
        Instructor editedInstructor = em.find(Instructor.class, id);
        editedInstructor.setFirstname(instructors.getFirstname());
        editedInstructor.setLastname(instructors.getLastname());
        editedInstructor.setEmail(instructors.getEmail());
        editedInstructor.setPhoneNumber(instructors.getPhoneNumber());
        em.merge(editedInstructor);
        em.getTransaction().commit();
    }

    @Override
    public List<Instructor> findAll() {
        em.getTransaction().begin();
        List<Instructor> instructors = em.createQuery("select u from Instructor u", Instructor.class).getResultList();
        em.getTransaction().commit();
        return instructors;

    }

    @Override
    public Instructor findById(Long id) {
        em.getTransaction().begin();
        Instructor instructors = em.find(Instructor.class,id);
        em.getTransaction().commit();
        return instructors;
    }
}
