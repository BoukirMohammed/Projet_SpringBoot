package com.projet.projet.services;

import com.projet.projet.entities.DossierAdministratif;
import com.projet.projet.entities.Eleve;
import com.projet.projet.entities.Filiere;
import com.projet.projet.repositories.EleveRepository;
import com.projet.projet.repositories.FiliereRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class EleveService {

    @Autowired
    private EleveRepository eleveRepo;
    @Autowired private FiliereRepository filiereRepo;

    public List<Eleve> getAllEleves() { return eleveRepo.findAll(); }
    public Eleve getEleveById(Integer id) { return eleveRepo.findById(id).orElse(null); }
    public void deleteEleve(Integer id) { eleveRepo.deleteById(id); }

    public void saveEleve(Eleve eleve, Integer idFiliere) {
        Filiere filiere = filiereRepo.findById(idFiliere).orElse(null);
        eleve.setFiliere(filiere);

        if (eleve.getId() == 0) {
            eleve = eleveRepo.save(eleve);

            DossierAdministratif dossier = new DossierAdministratif();
            dossier.setDateCreation(LocalDate.now());

            String codeFil = (filiere != null) ? filiere.getCode() : "TEMP";
            int annee = LocalDate.now().getYear();
            String numero = codeFil + "-" + annee + "-" + eleve.getId();

            dossier.setNumeroInscription(numero);

            eleve.setDossierAdministratif(dossier);
        }

        eleveRepo.save(eleve);
    }
}