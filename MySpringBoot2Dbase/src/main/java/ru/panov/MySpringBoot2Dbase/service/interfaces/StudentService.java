package ru.panov.MySpringBoot2Dbase.service.interfaces;

import org.springframework.stereotype.Service;
import ru.panov.MySpringBoot2Dbase.entity.Student;

import java.util.List;

@Service
public interface StudentService {
    List<Student> getAllStudents();
    Student saveStudent(Student student);
    Student getStudent(int id);
    void deleteStudent(int id);
}
