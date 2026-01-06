package com.projet.projet.controllers;

import com.projet.projet.entities.Eleve;
import com.projet.projet.services.EleveService;
import com.projet.projet.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private EleveService eleveService;
    @Autowired private FiliereService filiereService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("listeEleves", eleveService.getAllEleves());
        return "eleves/liste";
    }

    @GetMapping("/new")
    public String formAjout(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    @PostMapping("/save")
    public String save(Eleve eleve, @RequestParam("filiereId") Integer filiereId) {
        eleveService.saveEleve(eleve, filiereId);
        return "redirect:/eleves";
    }

    // 4. Supprimer
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }
}