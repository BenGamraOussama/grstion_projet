package tn.esprit.gestion_projet.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_projet.entities.Entreprise;
import tn.esprit.gestion_projet.repositories.EntrepriseRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {

    private EntrepriseRepository entrepriseRepository;

    @Override
    public Entreprise addOrUpdateEntreprise(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    @Override
    public List<Entreprise> findAllEntreprises() {
        return entrepriseRepository.findAll();
    }

    @Override
    public Entreprise findEntreprise(Long id) {
        return entrepriseRepository.findById(id).orElse(null);
    }

    @Override
    public void removeEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }
}
