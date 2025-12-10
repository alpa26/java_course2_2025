package ru.panov.MySpringBoot2Dbase.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.panov.MySpringBoot2Dbase.dao.DisciplineDAOImpl;
import ru.panov.MySpringBoot2Dbase.dao.StudentDAOImpl;
import ru.panov.MySpringBoot2Dbase.dao.interfaces.DisciplineDAO;
import ru.panov.MySpringBoot2Dbase.entity.Discipline;
import ru.panov.MySpringBoot2Dbase.service.interfaces.DisciplineService;

import java.util.List;

@Repository
@Transactional
public class DisciplineServiceImpl implements DisciplineService {
    private static final Logger log = LoggerFactory.getLogger(DisciplineDAOImpl.class);

    @Autowired
    private DisciplineDAO disciplineDAO;

    @Override
    @Transactional
    public List<Discipline> getAllDisciplines() { return disciplineDAO.getAllDisciplines();
    }

    @Override
    @Transactional
    public Discipline saveDiscipline(Discipline discipline) { return disciplineDAO.saveDiscipline(discipline);
    }

    @Override
    @Transactional
    public Discipline getDiscipline(int id) { return disciplineDAO.getDiscipline(id);}

    @Override
    @Transactional
    public void deleteDiscipline(int id) {
        disciplineDAO.deleteDiscipline(id);
    }
}
