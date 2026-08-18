package com.mbemnova.recensement.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Données envoyées par le frontend lors de l'enregistrement d'un ménage.
 * Seuls les champs saisis par l'agent recenseur figurent ici.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenageRequestDTO {

    @NotBlank(message = "Le nom du chef de ménage est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom du chef de ménage doit contenir entre 2 et 100 caractères")
    private String chefMenage;

    @NotBlank(message = "La zone est obligatoire")
    @Size(min = 2, max = 100, message = "La zone doit contenir entre 2 et 100 caractères")
    private String zone;

    @NotNull(message = "Le nombre de personnes est obligatoire")
    @Min(value = 1, message = "Un ménage doit compter au moins une personne")
    @Max(value = 30, message = "Au-delà de 30 personnes, la donnée est considérée comme suspecte")
    private Integer nombrePersonnes;

    @NotNull(message = "L'âge moyen est obligatoire")
    @DecimalMin(value = "0.0", message = "L'âge moyen ne peut pas être négatif")
    @DecimalMax(value = "120.0", message = "L'âge moyen doit rester dans une borne réaliste (0-120)")
    private Double ageMoyen;

    @NotBlank(message = "Le type de logement est obligatoire")
    @Size(min = 2, max = 50, message = "Le type de logement doit contenir entre 2 et 50 caractères")
    private String typeLogement;
}
