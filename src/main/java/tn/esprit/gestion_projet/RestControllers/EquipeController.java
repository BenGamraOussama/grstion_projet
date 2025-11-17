package tn.esprit.gestion_projet.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_projet.entities.Equipe;
import tn.esprit.gestion_projet.services.IEquipeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/equipe")
public class EquipeController {

    private IEquipeService equipeService;

    @PostMapping
    public Equipe addEquipe(@RequestBody Equipe equipe) {
        return equipeService.addOrUpdateEquipe(equipe);
    }

    @PutMapping
    public Equipe updateEquipe(@RequestBody Equipe equipe) {
        return equipeService.addOrUpdateEquipe(equipe);
    }

    @GetMapping
    public List<Equipe> findAllEquipes() {
        return equipeService.findAllEquipes();
    }

    @GetMapping("/{id}")
    public Equipe findEquipe(@PathVariable Long id) {
        return equipeService.findEquipe(id);
    }

    @DeleteMapping("/{id}")
    public void removeEquipe(@PathVariable Long id) {
        equipeService.removeEquipe(id);
    }
}
