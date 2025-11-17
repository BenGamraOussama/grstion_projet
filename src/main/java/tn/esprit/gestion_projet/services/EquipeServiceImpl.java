package tn.esprit.gestion_projet.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_projet.entities.Equipe;
import tn.esprit.gestion_projet.repositories.EquipeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    private EquipeRepository equipeRepository;

    @Override
    public Equipe addOrUpdateEquipe(Equipe equipe) {
        return equipeRepository.save(equipe);
    }

    @Override
    public List<Equipe> findAllEquipes() {
        return equipeRepository.findAll();
    }

    @Override
    public Equipe findEquipe(Long id) {
        return equipeRepository.findById(id).orElse(null);
    }

    @Override
    public void removeEquipe(Long id) {
        equipeRepository.deleteById(id);
    }
}
