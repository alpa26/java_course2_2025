package ru.panov.MyUiRestDbService.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.panov.MyUiRestDbService.entity.Discipline;

@Repository
public interface DisciplineRepository extends JpaRepository<Discipline,Integer> {
}

