package tn.esprit.gestion_projet.services;

import tn.esprit.gestion_projet.entities.ProjetDetail;

import java.util.List;

public interface IProjetDetailService {
    ProjetDetail addOrUpdateProjetDetail(ProjetDetail projetDetail);
    List<ProjetDetail> findAllProjetDetails();
    ProjetDetail findProjetDetail(Long id);
    void removeProjetDetail(Long id);
}
