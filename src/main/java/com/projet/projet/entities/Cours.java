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
}
