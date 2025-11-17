package tn.esprit.gestion_projet.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_projet.entities.ProjetDetail;
import tn.esprit.gestion_projet.repositories.ProjetDetailRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetDetailServiceImpl implements IProjetDetailService {

    private ProjetDetailRepository projetDetailRepository;

    @Override
    public ProjetDetail addOrUpdateProjetDetail(ProjetDetail projetDetail) {
        return projetDetailRepository.save(projetDetail);
    }

    @Override
    public List<ProjetDetail> findAllProjetDetails() {
        return projetDetailRepository.findAll();
    }

    @Override
    public ProjetDetail findProjetDetail(Long id) {
        return projetDetailRepository.findById(id).orElse(null);
    }

    @Override
    public void removeProjetDetail(Long id) {
        projetDetailRepository.deleteById(id);
    }
}
