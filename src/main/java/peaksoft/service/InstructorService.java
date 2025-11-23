package peaksoft.service;

import org.springframework.stereotype.Service;
import peaksoft.entyty.Instructor;

import java.util.List;

@Service
public interface InstructorService {
    void save(Instructor instructor);

    void delete(Long id);

    void update(Instructor instructor, Long id);

    List<Instructor> findAll();

    Instructor findById(Long id);

}
