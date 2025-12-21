package ru.panov.MyUiRestDbService.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.panov.MyUiRestDbService.entity.Discipline;
import ru.panov.MyUiRestDbService.dao.DisciplineRepository;

import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/discipline")
public class DisciplineController {
    @Autowired
    private DisciplineRepository disciplineRepository;

    public DisciplineController(DisciplineRepository disciplineRepository)
    {this.disciplineRepository = disciplineRepository;}

    @GetMapping({"/list","/"})
    public ModelAndView getAllDisciplines() {
        ModelAndView mav = new ModelAndView("list-disciplines");
        mav.addObject("disciplines",disciplineRepository.findAll());
        return mav;
    }

    @GetMapping("/addDisciplineForm")
    public ModelAndView addDiscipline() {
        ModelAndView mav = new ModelAndView( "add-discipline-form");
        Discipline discipline = new Discipline();
        mav.addObject("discipline", discipline);
        return mav;
    }

    @PostMapping("/saveDiscipline")
    public RedirectView saveDiscipline(@ModelAttribute Discipline discipline) {
        disciplineRepository.save(discipline);
        return new RedirectView( "list");
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView  showUpdateForm(@RequestParam Long disciplineId) {
        ModelAndView mav = new ModelAndView( "add-discipline-form");
        Optional<Discipline> optionaldiscipline =
                disciplineRepository.findById(Math.toIntExact(disciplineId));
        Discipline discipline = new Discipline();
        if(optionaldiscipline.isPresent()) {
            discipline = optionaldiscipline.get();
        }
        mav.addObject("discipline", discipline);
        return mav;
    }

    @GetMapping("/deleteDiscipline")
    public RedirectView deleteDiscipline(@RequestParam Long disciplineId, ModelAndView model) {
        disciplineRepository.deleteById(Math.toIntExact(disciplineId));
        return new RedirectView("list");
    }
}
