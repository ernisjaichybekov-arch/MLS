package peaksoft.repoImpl;

import java.util.List;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import peaksoft.entyty.Student;
import peaksoft.repoImpl.repoService.StudentsRepo;
@Repository
@RequiredArgsConstructor

public class StudentRepoImpl implements StudentsRepo {
    private final EntityManager em;
    @Override
    public void save(Student students) {
        em.getTransaction().begin();
        em.persist(students);
        em.getTransaction().commit();
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        Student students = em.find(Student.class,id);
        em.remove(students);
        em.getTransaction().commit();
    }

    @Override
    public void update(Student student, Long id) {
        em.getTransaction().begin();
        Student editedStudent = em.find(Student.class, id);
        editedStudent.setFirstName(student.getFirstName());
        editedStudent.setLastName(student.getLastName());
        editedStudent.setEmail(student.getEmail());
        em.merge(editedStudent);
        em.getTransaction().commit();
    }
    @Override
    public List<Student> findAll() {
        em.getTransaction().begin();
        List<Student> students = em.createQuery("select s from Student s", Student.class).getResultList();
        em.getTransaction().commit();
        return students;
    }

    @Override
    public Student findById(Long id) {
        em.getTransaction().begin();
        Student students = em.find(Student.class,id);
        em.getTransaction().commit();
        return students;
    }
}
