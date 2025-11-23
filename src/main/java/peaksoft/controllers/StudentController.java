package peaksoft.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.entyty.Instructor;
import peaksoft.entyty.Student;
import peaksoft.service.InstructorService;
import peaksoft.service.StudentService;
@Controller
@RequestMapping("/students")


public class StudentController {
    private final StudentService studentService;
    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping
    public String GetStudents(Model model) {
        model.addAttribute("studentter",studentService .findAll());
        return "/student";
    }
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("instructor") Student student) {
        studentService.save(student);
        return "redirect:/students";
    }
    @GetMapping ("/create")
    public String createStudent(Model model) {
        model.addAttribute("student", new Student());
        return "create.student";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        studentService.delete(id);
        return "redirect:/students";
    }
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable ("id") Long id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        return "edit.student";
    }
    @PostMapping("update/{id}")
    public String updateStudent(@ModelAttribute Student student,@PathVariable("id") Long id) {
        studentService.update(student, id);
        return "redirect:/students";
    }
}
