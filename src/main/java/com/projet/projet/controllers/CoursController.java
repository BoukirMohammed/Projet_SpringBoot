package com.projet.projet.controllers;

import com.projet.projet.entities.Cours;
import com.projet.projet.services.CoursService;
import com.projet.projet.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("listeCours", coursService.getAllCours());
        return "cours/liste";
    }

    @GetMapping("/new")
    public String formAjout(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/form";
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Integer id, Model model) {
        Cours cours = coursService.getCoursById(id);
        if (cours == null) {
            return "redirect:/cours";
        }
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/form";
    }

    @PostMapping("/save")
    public String save(Cours cours, @RequestParam(value = "filiereId", required = false) Integer filiereId) {
        coursService.saveCours(cours, filiereId);
        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }
}
