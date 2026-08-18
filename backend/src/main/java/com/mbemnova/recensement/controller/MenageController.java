package com.mbemnova.recensement.controller;

import com.mbemnova.recensement.dto.MenageRequestDTO;
import com.mbemnova.recensement.dto.MenageResponseDTO;
import com.mbemnova.recensement.dto.StatistiquesDTO;
import com.mbemnova.recensement.service.MenageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menages")
@RequiredArgsConstructor
@Tag(name = "Ménages", description = "Recensement des ménages camerounais")
public class MenageController {

    private final MenageService menageService;

    @PostMapping
    @Operation(summary = "Enregistrer un nouveau ménage")
    @ApiResponse(responseCode = "201", description = "Ménage créé avec succès")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public ResponseEntity<MenageResponseDTO> creerMenage(@Valid @RequestBody MenageRequestDTO requestDTO) {
        MenageResponseDTO cree = menageService.creerMenage(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @GetMapping
    @Operation(summary = "Récupérer la liste de tous les ménages enregistrés")
    @ApiResponse(responseCode = "200", description = "Liste des ménages")
    public ResponseEntity<List<MenageResponseDTO>> listerMenages() {
        return ResponseEntity.ok(menageService.listerMenages());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un ménage à partir de son identifiant")
    @ApiResponse(responseCode = "204", description = "Ménage supprimé avec succès")
    @ApiResponse(responseCode = "404", description = "Ménage introuvable")
    public ResponseEntity<Void> supprimerMenage(@PathVariable Long id) {
        menageService.supprimerMenage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/statistiques")
    @Operation(summary = "Récupérer les huit statistiques nationales calculées")
    @ApiResponse(responseCode = "200", description = "Statistiques calculées")
    public ResponseEntity<StatistiquesDTO> obtenirStatistiques() {
        return ResponseEntity.ok(menageService.calculerStatistiques());
    }
}
