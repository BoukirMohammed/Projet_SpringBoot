package com.projet.projet.services;

import com.projet.projet.entities.Cours;
import com.projet.projet.entities.Eleve;
import com.projet.projet.entities.Filiere;
import com.projet.projet.repositories.CoursRepository;
import com.projet.projet.repositories.EleveRepository;
import com.projet.projet.repositories.FiliereRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class FiliereService {

    @Autowired
    private FiliereRepository repo;

    @Autowired
    private CoursRepository coursRepo;

    @Autowired
    private EleveRepository eleveRepo;

    public List<Filiere> getAllFilieres() {
        return repo.findAll();
    }

    public Filiere getFiliereById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public void saveFiliere(Filiere f) {
        repo.save(f);
    }

    public void deleteFiliere(Integer id) {
        Filiere filiere = repo.findById(id).orElse(null);
        if (filiere != null) {
            // Unlink all Cours from this Filiere
            List<Cours> coursList = filiere.getListeCours();
            if (coursList != null) {
                for (Cours cours : coursList) {
                    cours.setFiliere(null);
                    coursRepo.save(cours);
                }
            }

            // Unlink all Eleves from this Filiere
            List<Eleve> eleveList = filiere.getListeEleve();
            if (eleveList != null) {
                for (Eleve eleve : eleveList) {
                    eleve.setFiliere(null);
                    eleveRepo.save(eleve);
                }
            }

            // Now delete the Filiere
            repo.deleteById(id);
        }
    }
}