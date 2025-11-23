package peaksoft.repoImpl.repoService;

import org.springframework.stereotype.Repository;
import peaksoft.entyty.Student;

import java.util.List;
@Repository
public interface StudentsRepo {
    void save(Student students);

    void delete(Long id);

    void update(Student student, Long id);

    List<Student> findAll();

    Student findById(Long id);
}
