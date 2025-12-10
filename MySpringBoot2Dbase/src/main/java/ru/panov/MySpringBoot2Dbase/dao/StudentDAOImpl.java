package ru.panov.MySpringBoot2Dbase.dao;

import jakarta.persistence.*;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.panov.MySpringBoot2Dbase.dao.interfaces.StudentDAO;
import ru.panov.MySpringBoot2Dbase.entity.Student;

import java.util.List;

@Repository
@Transactional
public class StudentDAOImpl implements StudentDAO {
    private static final Logger log = LoggerFactory.getLogger(StudentDAOImpl.class);


    @Autowired
    private EntityManager entityManager;

    @Override
    public List<Student> getAllStudents() {
        Query query = entityManager.createQuery( "from Student");
        List<Student> allStudents = query.getResultList();
        log.info("getAllStudents" + allStudents);
        return allStudents;
    }

    @Override
    public Student saveStudent(Student student) { return entityManager.merge(student); }


    @Override
    public Student getStudent(int id) { return entityManager.find(Student.class, id); }

    @Override
    public void deleteStudent(int id) {
        Query query = entityManager.createQuery( "delete from Student "  +" where id =:studentId");
        query.setParameter("studentId", id);
        query.executeUpdate();
    }
}
