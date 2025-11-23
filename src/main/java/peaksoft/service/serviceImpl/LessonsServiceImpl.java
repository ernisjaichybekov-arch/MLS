package peaksoft.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.entyty.Lesson;
import peaksoft.repoImpl.repoService.LessonsRepo;
import peaksoft.service.lessonService;
import java.util.List;
@Service
@RequiredArgsConstructor
public class LessonsServiceImpl implements lessonService {
    private final   LessonsRepo lessonsRepo;

    @Override
    public void save(Lesson lesson) {
        lessonsRepo.save(lesson);

    }

    @Override
    public void delete(Long id) {
        lessonsRepo.delete(id);

    }

    @Override
    public void update(Lesson lesson, Long id) {
        lessonsRepo.update(lesson, id);

    }

    @Override
    public List<Lesson> findAll() {
        return lessonsRepo.findAll();
    }

    @Override
    public Lesson findById(Long id) {
        return lessonsRepo.findById(id);
    }
}