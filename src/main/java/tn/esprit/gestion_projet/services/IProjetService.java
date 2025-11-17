package tn.esprit.gestion_projet.services;

import tn.esprit.gestion_projet.entities.Projet;

import java.util.List;

public interface IProjetService {
    Projet addOrUpdateProjet(Projet projet);
    List<Projet> findAllProjets();
    Projet findProjet(Long id);
    void removeProjet(Long id);
}
