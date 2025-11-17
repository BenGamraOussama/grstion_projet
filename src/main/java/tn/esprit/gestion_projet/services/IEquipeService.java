package tn.esprit.gestion_projet.services;

import tn.esprit.gestion_projet.entities.Equipe;

import java.util.List;

public interface IEquipeService {
    Equipe addOrUpdateEquipe(Equipe equipe);
    List<Equipe> findAllEquipes();
    Equipe findEquipe(Long id);
    void removeEquipe(Long id);
}
