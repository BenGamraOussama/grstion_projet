package tn.esprit.gestion_projet.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_projet.entities.Projet;
import tn.esprit.gestion_projet.repositories.ProjetRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    private ProjetRepository projetRepository;

    @Override
    public Projet addOrUpdateProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public List<Projet> findAllProjets() {
        return projetRepository.findAll();
    }

    @Override
    public Projet findProjet(Long id) {
        return projetRepository.findById(id).orElse(null);
    }

    @Override
    public void removeProjet(Long id) {
        projetRepository.deleteById(id);
    }
}
