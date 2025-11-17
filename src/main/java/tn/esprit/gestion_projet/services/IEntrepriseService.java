package tn.esprit.gestion_projet.services;

import tn.esprit.gestion_projet.entities.Entreprise;

import java.util.List;

public interface IEntrepriseService {
    Entreprise addOrUpdateEntreprise(Entreprise entreprise);
    List<Entreprise> findAllEntreprises();
    Entreprise findEntreprise(Long id);
    void removeEntreprise(Long id);
}
