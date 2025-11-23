package peaksoft.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.entyty.Student;
import peaksoft.repoImpl.repoService.StudentsRepo;
import peaksoft.service.StudentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentsServiceImpl implements StudentService {
    private final StudentsRepo studentsRepo;

    @Override
    public void save(Student student) {
        studentsRepo.save(student);

    }

    @Override
    public void delete(Long id) {
        studentsRepo.delete(id);

    }

    @Override
    public void update(Student student, Long id) {
        studentsRepo.update(student, id);
    }

    @Override
    public List<Student> findAll() {
        return studentsRepo.findAll();
    }

    @Override
    public Student findById(Long id) {
        return studentsRepo.findById(id);
    }
}