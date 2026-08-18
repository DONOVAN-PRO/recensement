package com.mbemnova.recensement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend lorsqu'on affiche un ménage.
 * Inclut l'identifiant et les deux dates générées automatiquement.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MenageResponseDTO {
    private Long id;
    private String chefMenage;
    private String zone;
    private Integer nombrePersonnes;
    private Double ageMoyen;
    private String typeLogement;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDerniereModification;
}
