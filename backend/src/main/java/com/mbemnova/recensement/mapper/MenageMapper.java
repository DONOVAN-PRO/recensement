package com.mbemnova.recensement.mapper;

import com.mbemnova.recensement.dto.MenageRequestDTO;
import com.mbemnova.recensement.dto.MenageResponseDTO;
import com.mbemnova.recensement.entity.Menage;

/**
 * Mapping entité <-> DTO dans les deux sens.
 * L'entité Ménage n'est jamais exposée directement à travers l'API.
 */
public class MenageMapper {

    private MenageMapper() {
        // classe utilitaire
    }

    public static Menage toEntity(MenageRequestDTO dto) {
        return Menage.builder()
                .chefMenage(dto.getChefMenage())
                .zone(dto.getZone())
                .nombrePersonnes(dto.getNombrePersonnes())
                .ageMoyen(dto.getAgeMoyen())
                .typeLogement(dto.getTypeLogement())
                .build();
    }

    public static MenageResponseDTO toResponseDTO(Menage menage) {
        return MenageResponseDTO.builder()
                .id(menage.getId())
                .chefMenage(menage.getChefMenage())
                .zone(menage.getZone())
                .nombrePersonnes(menage.getNombrePersonnes())
                .ageMoyen(menage.getAgeMoyen())
                .typeLogement(menage.getTypeLogement())
                .dateCreation(menage.getDateCreation())
                .dateDerniereModification(menage.getDateDerniereModification())
                .build();
    }
}
