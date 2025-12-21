package ru.panov.MyUiRestDbService.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.panov.MyUiRestDbService.entity.Student;
import ru.panov.MyUiRestDbService.dao.StudentRepository;

import java.util.Optional;

@RestController
@Slf4j
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @GetMapping({"/list","/"})
    public ModelAndView getAllStudents() {
        ModelAndView mav = new ModelAndView("list-students");
        mav.addObject("students",studentRepository.findAll());
        return mav;
    }

    @GetMapping("/addStudentForm")
    public ModelAndView addStudent() {
        ModelAndView mav = new ModelAndView( "add-student-form");
        Student student = new Student();
        mav.addObject("student", student);
        return mav;
    }

    @PostMapping("/saveStudent")
    public RedirectView saveStudent(@ModelAttribute Student student) {
        studentRepository.save(student);
        return new RedirectView( "list");
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView  showUpdateForm(@RequestParam Long studentId) {
        ModelAndView mav = new ModelAndView( "add-student-form");
        Optional<Student> optionalStudent = studentRepository.findById(Math.toIntExact(studentId));
        Student student = new Student();
        if(optionalStudent.isPresent())
            student = optionalStudent.get();
        mav.addObject("student", student);
        return mav;
    }

    @GetMapping("/deleteStudent")
    public RedirectView deleteStudent(@RequestParam Long studentId, ModelAndView model) {
        studentRepository.deleteById(Math.toIntExact(studentId));
        return new RedirectView("list");
    }
}
