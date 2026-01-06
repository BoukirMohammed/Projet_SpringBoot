package com.projet.projet.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Entity
public class Eleve {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String prenom;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="dossier_administrative_id")
    private DossierAdministratif dossierAdministratif;

    @ManyToMany
    @JoinTable(
      name="Eleve_Cours",
      joinColumns=@JoinColumn(name="id_eleve"),
      inverseJoinColumns=@JoinColumn(name="id_cours")
    )
    private List<Cours> cours;

    @ManyToOne
    @JoinColumn(name="filiere_id")
    private Filiere filiere;

    // --- CONSTRUCTEURS ---
    public Eleve() {}

    // --- GETTERS ET SETTERS ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public DossierAdministratif getDossierAdministratif() { return dossierAdministratif; }
    public void setDossierAdministratif(DossierAdministratif dossierAdministratif) { this.dossierAdministratif = dossierAdministratif; }

    public List<Cours> getCours() { return cours; }
    public void setCours(List<Cours> cours) { this.cours = cours; }

    public Filiere getFiliere() { return filiere; }
    public void setFiliere(Filiere filiere) { this.filiere = filiere; }
}
