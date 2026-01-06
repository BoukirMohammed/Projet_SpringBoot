package com.projet.projet.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;
    private String intitule;

    @ManyToMany(mappedBy="cours")
    private List<Eleve> listeEleve;

    @ManyToOne
    @JoinColumn(name="filiere_id")
    private Filiere filiere;

    // --- GETTERS ET SETTERS MANUELS (Pour corriger l'erreur de compilation) ---

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public List<Eleve> getListeEleve() {
        return listeEleve;
    }

    public void setListeEleve(List<Eleve> listeEleve) {
        this.listeEleve = listeEleve;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }
}