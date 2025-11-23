package peaksoft.repoImpl.repoService;

import org.springframework.stereotype.Repository;
import peaksoft.entyty.Instructor;

import java.util.List;

@Repository
public interface InstructorsRepo {
    void save(Instructor instructors);

    void delete(Long id);

    void update(Instructor instructors, Long id);

    List<Instructor> findAll();

    Instructor findById(Long id);
}
