package ru.panov.MySpringBoot2Dbase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.panov.MySpringBoot2Dbase.entity.Student;
import ru.panov.MySpringBoot2Dbase.service.interfaces.StudentService;

import java.util.List;
@RestController
@RequestMapping("/api")
public class MyController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<?> allStudents() {
        try {
            List<Student> allStudents = studentService.getAllStudents();
            return ResponseEntity.ok().body(allStudents);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<?> getStudent(@PathVariable("id") int id) {
        try {
            Student st =studentService.getStudent(id);
            return ResponseEntity.ok().body(st);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @PostMapping("/students")
    public ResponseEntity<?> saveStudent(@RequestBody Student student) {
        try {
            Student st =studentService.saveStudent(student);
            return ResponseEntity.ok().body(st);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @PutMapping("/students")
    public ResponseEntity<?> updateStudent(@RequestBody Student student) {
        try {
            Student st = studentService.saveStudent(student);
            return ResponseEntity.ok().body(st);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable("id") int id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.ok().body("Ok");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }
}
