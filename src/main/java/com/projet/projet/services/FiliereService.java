package com.projet.projet.services;

import com.projet.projet.entities.Filiere;
import com.projet.projet.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereService {


    @Autowired
    private FiliereRepository repo;
    public List<Filiere> getAllFilieres() { return repo.findAll(); }
    public void saveFiliere(Filiere f) { repo.save(f); }
}