package peaksoft.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.entyty.Course;
import peaksoft.service.CourseService;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;


    @GetMapping()
    public String getCourses(Model model) {
        model.addAttribute("courses",courseService.findAll());
        return "/courses";
    }
    @GetMapping("/new")
    private String SaveNewCourse(Model model) {
        model.addAttribute("course", new Course());
        return "redirect:/instructors";
    }
    @GetMapping("/create")
    public String createCourse(Model model) {
        model.addAttribute("course", new Course());
        return "create.course";
    }
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseService.delete(id);
        return "redirect:/courses";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course) {
        courseService.save(course);
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String editCourse(@PathVariable("id") Long id, Model model) {
        model.addAttribute("course", courseService.findById(id));

        return "edit.courses";
    }
    @PostMapping("/update/{id}")
    public String updateCourse(@ModelAttribute Course course, @PathVariable("id") Long id) {
        courseService.update(course, id);
        return "redirect:/courses";
    }
    @GetMapping("/getLessonsById/{id}")
    public String getLessonsById(@PathVariable("id") Long id, Model model) {
        model.addAttribute("getlessonbyid", courseService.findById(id).getLessons());
        return "getLessonsById";
    }

}
