package peaksoft.service.serviceImpl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.entyty.Instructor;
import peaksoft.repoImpl.repoService.InstructorsRepo;
import peaksoft.service.InstructorService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorsServiceImpl implements InstructorService {
    private final  InstructorsRepo instructorsRepo;

    @Override
    public void save(Instructor instructor) {
        instructorsRepo.save(instructor);


    }

    @Override
    public void delete(Long id) {
        instructorsRepo.delete(id);

    }

    @Override
    public void update(Instructor instructor, Long id) {
        instructorsRepo.update(instructor, id);

    }

    @Override
    public List<Instructor> findAll() {
        return instructorsRepo.findAll();
    }

    @Override
    public Instructor findById(Long id) {
        return instructorsRepo.findById(id);
    }
}
