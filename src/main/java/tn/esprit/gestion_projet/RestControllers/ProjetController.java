package tn.esprit.gestion_projet.RestControllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_projet.entities.Projet;
import tn.esprit.gestion_projet.services.IProjetService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/projet")
@Tag(name ="gestion de projet")
public class ProjetController {

    private IProjetService projetService;

    @PostMapping
    public Projet addProjet(@RequestBody Projet projet) {
        return projetService.addOrUpdateProjet(projet);
    }

    @PutMapping
    public Projet updateProjet(@RequestBody Projet projet) {
        return projetService.addOrUpdateProjet(projet);
    }

    @Operation(description = "Liste tous les projets")
    @GetMapping
    public List<Projet> findAllProjets() {
        return projetService.findAllProjets();
    }

    @GetMapping("/{id}")
    public Projet findProjet(@PathVariable Long id) {
        return projetService.findProjet(id);
    }

    @DeleteMapping("/{id}")
    public void removeProjet(@PathVariable Long id) {
        projetService.removeProjet(id);
    }
}
