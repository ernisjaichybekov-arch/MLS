package peaksoft.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.entyty.Course;
import peaksoft.entyty.Instructor;
import peaksoft.service.InstructorService;

@Controller
@RequestMapping("/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public String GetInstructors(Model model) {
        model.addAttribute("instructorlor", instructorService.findAll());
        return "/instructor";
    }
    @PostMapping("/save")
    public String saveInstructor(@ModelAttribute("instructor") Instructor instructor) {
        instructorService.save(instructor);
        return "redirect:/instructors";
    }
    @GetMapping("/create")
    public String createInstructor(Model model) {
        model.addAttribute("instructor", new Instructor());
        return "create.instructors";
    }
    @GetMapping("/delete/{id}")
    public String deleteInstructor(@PathVariable ("id") Long id) {
        instructorService.delete(id);
        return "redirect:/instructors";
    }
    @GetMapping("/edit/{id}")
    public String editInstructor(@PathVariable ("id") Long id, Model model) {
        model.addAttribute("instructor", instructorService.findById(id));
        return "edit.instructors";
    }
    @PostMapping("/update/{id}")
    public String updateInstructor(@ModelAttribute Instructor instructor,@PathVariable("id") Long id) {
        instructorService.update(instructor, id);
        return "redirect:/instructors";
    }
}
