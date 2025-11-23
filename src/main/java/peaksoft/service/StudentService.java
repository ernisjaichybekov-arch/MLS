package peaksoft.service;

import org.springframework.stereotype.Service;
import peaksoft.entyty.Student;

import java.util.List;

@Service
public interface StudentService {
    void save(Student student);

    void delete(Long id);

    void update(Student student, Long id);

    List<Student> findAll();

    Student findById(Long id);
}
