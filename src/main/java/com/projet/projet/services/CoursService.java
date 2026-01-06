package com.projet.projet.services;

import com.projet.projet.entities.Cours;
import com.projet.projet.entities.Filiere;
import com.projet.projet.repositories.CoursRepository;
import com.projet.projet.repositories.FiliereRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CoursService {

    @Autowired
    private CoursRepository coursRepo;

    @Autowired
    private FiliereRepository filiereRepo;

    public List<Cours> getAllCours() {
        return coursRepo.findAll();
    }

    public Cours getCoursById(Integer id) {
        return coursRepo.findById(id).orElse(null);
    }

    public void deleteCours(Integer id) {
        coursRepo.deleteById(id);
    }

    public void saveCours(Cours cours, Integer filiereId) {
        if (filiereId != null) {
            Filiere filiere = filiereRepo.findById(filiereId).orElse(null);
            cours.setFiliere(filiere);
        } else {
            cours.setFiliere(null);
        }
        coursRepo.save(cours);
    }
}
