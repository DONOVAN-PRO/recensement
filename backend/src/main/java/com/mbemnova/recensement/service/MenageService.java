package com.mbemnova.recensement.service;

import com.mbemnova.recensement.dto.MenageRequestDTO;
import com.mbemnova.recensement.dto.MenageResponseDTO;
import com.mbemnova.recensement.dto.StatistiquesDTO;
import com.mbemnova.recensement.entity.Menage;
import com.mbemnova.recensement.exception.MenageNotFoundException;
import com.mbemnova.recensement.mapper.MenageMapper;
import com.mbemnova.recensement.repository.MenageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Toute la logique métier du recensement vit ici : le contrôleur
 * ne fait que recevoir la requête et déléguer au service.
 */
@Service
@RequiredArgsConstructor
public class MenageService {

    /** Un ménage est considéré en situation de surpeuplement au-delà de ce seuil de personnes. */
    private static final int SEUIL_SURPEUPLEMENT = 6;

    private final MenageRepository menageRepository;

    public MenageResponseDTO creerMenage(MenageRequestDTO requestDTO) {
        Menage menage = MenageMapper.toEntity(requestDTO);
        Menage enregistre = menageRepository.save(menage);
        return MenageMapper.toResponseDTO(enregistre);
    }

    public List<MenageResponseDTO> listerMenages() {
        return menageRepository.findAll()
                .stream()
                .map(MenageMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void supprimerMenage(Long id) {
        if (!menageRepository.existsById(id)) {
            throw new MenageNotFoundException(id);
        }
        menageRepository.deleteById(id);
    }

    public StatistiquesDTO calculerStatistiques() {
        List<Menage> menages = menageRepository.findAll();

        if (menages.isEmpty()) {
            return StatistiquesDTO.builder()
                    .populationTotale(0)
                    .nombreMenages(0)
                    .tailleMoyenneMenage(0)
                    .zonePlusPeuplee(null)
                    .zoneAgeMoyenLePlusBas(null)
                    .zoneAgeMoyenLePlusEleve(null)
                    .zoneTauxSurpeuplementLePlusEleve(null)
                    .typeLogementDominantParZone(Collections.emptyMap())
                    .build();
        }

        // Regroupement par zone, réutilisé pour plusieurs statistiques
        Map<String, List<Menage>> parZone = menages.stream()
                .collect(Collectors.groupingBy(Menage::getZone));

        // 1. Population totale recensée
        long populationTotale = menages.stream()
                .mapToLong(Menage::getNombrePersonnes)
                .sum();

        // 2. Nombre de ménages enregistrés
        long nombreMenages = menages.size();

        // 3. Taille moyenne d'un ménage
        double tailleMoyenneMenage = (double) populationTotale / nombreMenages;

        // 4. Zone avec le plus grand nombre d'habitants
        String zonePlusPeuplee = parZone.entrySet().stream()
                .max(Comparator.comparingLong(e ->
                        e.getValue().stream().mapToLong(Menage::getNombrePersonnes).sum()))
                .map(Map.Entry::getKey)
                .orElse(null);

        // 5. Zone avec l'âge moyen le plus bas (moyenne des ageMoyen des ménages de la zone)
        String zoneAgeMoyenLePlusBas = parZone.entrySet().stream()
                .min(Comparator.comparingDouble(e -> moyenneAge(e.getValue())))
                .map(Map.Entry::getKey)
                .orElse(null);

        // 6. Zone avec l'âge moyen le plus élevé
        String zoneAgeMoyenLePlusEleve = parZone.entrySet().stream()
                .max(Comparator.comparingDouble(e -> moyenneAge(e.getValue())))
                .map(Map.Entry::getKey)
                .orElse(null);

        // 7. Zone avec le taux de surpeuplement le plus élevé
        // Taux = proportion de ménages de la zone comptant plus de SEUIL_SURPEUPLEMENT personnes
        String zoneTauxSurpeuplementLePlusEleve = parZone.entrySet().stream()
                .max(Comparator.comparingDouble(e -> tauxSurpeuplement(e.getValue())))
                .map(Map.Entry::getKey)
                .orElse(null);

        // 8. Type de logement dominant, pour chaque zone
        Map<String, String> typeLogementDominantParZone = new LinkedHashMap<>();
        parZone.forEach((zone, listeMenages) ->
                typeLogementDominantParZone.put(zone, typeLogementDominant(listeMenages)));

        return StatistiquesDTO.builder()
                .populationTotale(populationTotale)
                .nombreMenages(nombreMenages)
                .tailleMoyenneMenage(arrondir(tailleMoyenneMenage))
                .zonePlusPeuplee(zonePlusPeuplee)
                .zoneAgeMoyenLePlusBas(zoneAgeMoyenLePlusBas)
                .zoneAgeMoyenLePlusEleve(zoneAgeMoyenLePlusEleve)
                .zoneTauxSurpeuplementLePlusEleve(zoneTauxSurpeuplementLePlusEleve)
                .typeLogementDominantParZone(typeLogementDominantParZone)
                .build();
    }

    private double moyenneAge(List<Menage> menages) {
        return menages.stream()
                .mapToDouble(Menage::getAgeMoyen)
                .average()
                .orElse(0.0);
    }

    private double tauxSurpeuplement(List<Menage> menages) {
        long enSurpeuplement = menages.stream()
                .filter(m -> m.getNombrePersonnes() > SEUIL_SURPEUPLEMENT)
                .count();
        return (double) enSurpeuplement / menages.size();
    }

    private String typeLogementDominant(List<Menage> menages) {
        return menages.stream()
                .collect(Collectors.groupingBy(Menage::getTypeLogement, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    private double arrondir(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }
}
