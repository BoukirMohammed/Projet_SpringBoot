package com.projet.projet.controllers;

import com.projet.projet.entities.Filiere;
import com.projet.projet.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("listeFilieres", filiereService.getAllFilieres());
        return "filieres/liste";
    }

    @GetMapping("/new")
    public String formAjout(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @GetMapping("/edit/{id}")
    public String formEdit(@PathVariable Integer id, Model model) {
        Filiere filiere = filiereService.getFiliereById(id);
        if (filiere == null) {
            return "redirect:/filieres";
        }
        model.addAttribute("filiere", filiere);
        return "filieres/form";
    }

    @PostMapping("/save")
    public String save(Filiere filiere) {
        filiereService.saveFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }
}
