package peaksoft.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.entyty.Lesson;
import peaksoft.entyty.Student;
import peaksoft.service.CourseService;
import peaksoft.service.lessonService;

@Controller
@RequestMapping("lessons")
@RequiredArgsConstructor
public class LessonController {
    private final lessonService lessonService;
    private final CourseService courseService;

    //    @Autowired
//   public LessonController(lessonService lessonService, @Qualifier("courseService") CourseService courseService) {
//       this.lessonService = lessonService;
//        this.courseService = courseService;
//    }
    @GetMapping
    public String GetLessons(Model model) {
        model.addAttribute("lessondor", lessonService.findAll());
        return "/lesson";
    }
    @GetMapping ("/create")
    public String createLesson(Model model) {
        model.addAttribute("lessonL", new Lesson());
        model.addAttribute("courses", courseService.findAll());
        return "/creatinglesson";
    }
    @GetMapping("/delete/{id}")
    public String deleteLesson(@PathVariable("id") Long id) {
        lessonService.delete(id);
        return "redirect:/lessons";
    }
    @GetMapping("/edit/{id}")
    public String editLesson(@PathVariable ("id") Long id, Model model) {
        model.addAttribute("lesson", lessonService.findById(id));
        return "edit.lessons";
    }
    @PostMapping("update/{id}")
    public String updateLesson(@ModelAttribute("lesson") Lesson lesson,@PathVariable("id") Long id) {
        lessonService.update(lesson, id);
        return "redirect:/lessons";
    }

    @PostMapping("/save")
    public String saveLesson(@ModelAttribute("lessonL") Lesson lessonL) {
        lessonService.save(lessonL);
        return "redirect:/lessons";
    }
}