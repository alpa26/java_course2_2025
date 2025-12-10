package ru.panov.MySpringBoot2Dbase.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.panov.MySpringBoot2Dbase.dao.interfaces.DisciplineDAO;
import ru.panov.MySpringBoot2Dbase.entity.Discipline;

import java.util.List;

@Repository
@Transactional
public class DisciplineDAOImpl implements DisciplineDAO {
    private static final Logger log = LoggerFactory.getLogger(DisciplineDAOImpl.class);

    @Autowired
    private EntityManager entityManager;

    @Override
    public List<Discipline> getAllDisciplines() {
        Query query = entityManager.createQuery( "from Discipline");
        List<Discipline> allDisciplines = query.getResultList();
        log.info("getAllDisciplines" + allDisciplines);
        return allDisciplines;
    }

    @Override
    public Discipline saveDiscipline(Discipline discipline) {
        return entityManager.merge(discipline);
    }

    @Override
    public Discipline getDiscipline(int id) {
        return entityManager.find(Discipline.class, id);
    }

    @Override
    public void deleteDiscipline(int id) {
        Query query = entityManager.createQuery( "delete from Discipline "  +
                                                    " where id =:disciplineId");
        query.setParameter("disciplineId", id);
        query.executeUpdate();
    }
}
