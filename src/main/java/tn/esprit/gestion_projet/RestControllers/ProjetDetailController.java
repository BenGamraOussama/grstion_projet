package tn.esprit.gestion_projet.RestControllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_projet.entities.ProjetDetail;
import tn.esprit.gestion_projet.services.IProjetDetailService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/projetDetail")
public class ProjetDetailController {

    private IProjetDetailService projetDetailService;

    @PostMapping
    public ProjetDetail addProjetDetail(@RequestBody ProjetDetail projetDetail) {
        return projetDetailService.addOrUpdateProjetDetail(projetDetail);
    }

    @PutMapping
    public ProjetDetail updateProjetDetail(@RequestBody ProjetDetail projetDetail) {
        return projetDetailService.addOrUpdateProjetDetail(projetDetail);
    }

    @GetMapping
    public List<ProjetDetail> findAllProjetDetails() {
        return projetDetailService.findAllProjetDetails();
    }

    @GetMapping("/{id}")
    public ProjetDetail findProjetDetail(@PathVariable Long id) {
        return projetDetailService.findProjetDetail(id);
    }

    @DeleteMapping("/{id}")
    public void removeProjetDetail(@PathVariable Long id) {
        projetDetailService.removeProjetDetail(id);
    }
}
