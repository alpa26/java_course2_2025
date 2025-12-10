package ru.panov.MySpringBoot2Dbase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.panov.MySpringBoot2Dbase.entity.Discipline;
import ru.panov.MySpringBoot2Dbase.service.interfaces.DisciplineService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;

    @GetMapping("/disciplines")
    public ResponseEntity<?> allDisciplines() {
        try {
            List<Discipline> allDisciplines = disciplineService.getAllDisciplines();
            return ResponseEntity.ok().body(allDisciplines);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }
    @GetMapping("/disciplines/{id}")
    public ResponseEntity<?> getDiscipline(@PathVariable("id") int id) {
        try {
            Discipline st =disciplineService.getDiscipline(id);
            return ResponseEntity.ok().body(st);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @PostMapping("/disciplines")
    public ResponseEntity<?> saveDiscipline(@RequestBody Discipline Discipline) {
        try {
            Discipline st =disciplineService.saveDiscipline(Discipline);
            return ResponseEntity.ok().body(st);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @PutMapping("/disciplines")
    public ResponseEntity<?> updateDiscipline(@RequestBody Discipline Discipline) {
        try {
            Discipline st = disciplineService.saveDiscipline(Discipline);
            return ResponseEntity.ok().body(st);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<?> deleteDiscipline(@PathVariable("id") int id) {
        try {
            disciplineService.deleteDiscipline(id);
            return ResponseEntity.ok().body("Ok");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e);
        }
    }
}
