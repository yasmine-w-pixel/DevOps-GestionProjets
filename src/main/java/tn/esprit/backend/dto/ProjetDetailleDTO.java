package tn.esprit.backend.dto;

import java.time.LocalDate;

/**
 * Objet de transfert (DTO) utilisé pour recevoir un projet détaillé depuis l'API,
 * au lieu d'exposer directement l'entité JPA.
 */
public record ProjetDetailleDTO(Long id, String description, String technologie,
                                Double coutProvisoire, LocalDate dateDebut) {
}
