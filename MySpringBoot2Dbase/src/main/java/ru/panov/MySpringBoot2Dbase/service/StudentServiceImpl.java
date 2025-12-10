package ru.panov.MySpringBoot2Dbase.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.panov.MySpringBoot2Dbase.dao.StudentDAOImpl;
import ru.panov.MySpringBoot2Dbase.dao.interfaces.StudentDAO;
import ru.panov.MySpringBoot2Dbase.entity.Student;
import ru.panov.MySpringBoot2Dbase.service.interfaces.StudentService;

import java.util.List;

@Repository
@Transactional
public class StudentServiceImpl implements StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentDAOImpl.class);

    @Autowired
    private StudentDAO studentDAO;

    @Override
    @Transactional
    public List<Student> getAllStudents() { return studentDAO.getAllStudents();
    }

    @Override
    @Transactional
    public Student saveStudent(Student student) { return studentDAO.saveStudent(student);
    }

    @Override
    @Transactional
    public Student getStudent(int id) { return studentDAO.getStudent(id); }

    @Override
    @Transactional
    public void deleteStudent(int id){ studentDAO.deleteStudent(id);
    }
}
