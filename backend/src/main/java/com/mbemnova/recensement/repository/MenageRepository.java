package com.mbemnova.recensement.repository;

import com.mbemnova.recensement.entity.Menage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenageRepository extends JpaRepository<Menage, Long> {

    /**
     * Récupère tous les ménages d'une zone donnée.
     * Utile pour construire les statistiques par zone.
     */
    List<Menage> findByZone(String zone);

    List<Menage> findByZoneIgnoreCase(String zone);
}
