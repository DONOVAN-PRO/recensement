package com.mbemnova.recensement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

/**
 * Les huit statistiques nationales calculées à partir des ménages recensés.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StatistiquesDTO {

    /** 1. Population totale recensée */
    private long populationTotale;

    /** 2. Nombre de ménages enregistrés */
    private long nombreMenages;

    /** 3. Taille moyenne d'un ménage */
    private double tailleMoyenneMenage;

    /** 4. Zone avec le plus grand nombre d'habitants */
    private String zonePlusPeuplee;

    /** 5. Zone avec l'âge moyen le plus bas */
    private String zoneAgeMoyenLePlusBas;

    /** 6. Zone avec l'âge moyen le plus élevé */
    private String zoneAgeMoyenLePlusEleve;

    /** 7. Zone avec le taux de surpeuplement le plus élevé */
    private String zoneTauxSurpeuplementLePlusEleve;

    /** 8. Type de logement dominant, pour chaque zone */
    private Map<String, String> typeLogementDominantParZone;
}
