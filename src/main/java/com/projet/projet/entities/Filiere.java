package com.projet.projet.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
public class Filiere {
    @Id
    private int id;
    private String nom;
    private String code;
    @OneToMany(mappedBy="filiere")
    private List<Cours> listeCours;

    @OneToMany(mappedBy="filiere")
    private List<Eleve> listeEleve;
    // --- CONSTRUCTEURS ---
    public Filiere() {}

    // --- GETTERS ET SETTERS ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public List<Cours> getListeCours() { return listeCours; }
    public void setListeCours(List<Cours> listeCours) { this.listeCours = listeCours; }

    public List<Eleve> getListeEleve() { return listeEleve; }
    public void setListeEleve(List<Eleve> listeEleve) { this.listeEleve = listeEleve; }
}
