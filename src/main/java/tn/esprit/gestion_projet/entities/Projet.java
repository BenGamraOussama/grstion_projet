package tn.esprit.gestion_projet.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Projet implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sujet;

    @OneToOne
    @JoinColumn(name = "projetDetail_id")
    private ProjetDetail projetDetail;

    @ManyToMany(mappedBy = "projets")
    @JsonIgnore
    private Set<Equipe> equipes;
}
