package tn.esprit.gestion_projet.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_projet.entities.Entreprise;
import tn.esprit.gestion_projet.services.IEntrepriseService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/entreprise")
public class EntrepriseController {

    private IEntrepriseService entrepriseService;

    @PostMapping
    public Entreprise addEntreprise(@RequestBody Entreprise entreprise) {
        return entrepriseService.addOrUpdateEntreprise(entreprise);
    }

    @PutMapping
    public Entreprise updateEntreprise(@RequestBody Entreprise entreprise) {
        return entrepriseService.addOrUpdateEntreprise(entreprise);
    }

    @GetMapping
    public List<Entreprise> findAllEntreprises() {
        return entrepriseService.findAllEntreprises();
    }

    @GetMapping("/{id}")
    public Entreprise findEntreprise(@PathVariable Long id) {
        return entrepriseService.findEntreprise(id);
    }

    @DeleteMapping("/{id}")
    public void removeEntreprise(@PathVariable Long id) {
        entrepriseService.removeEntreprise(id);
    }
}
