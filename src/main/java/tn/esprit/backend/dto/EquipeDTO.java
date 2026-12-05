package tn.esprit.backend.dto;

/**
 * Objet de transfert (DTO) utilisé pour recevoir une équipe depuis l'API,
 * au lieu d'exposer directement l'entité JPA.
 */
public record EquipeDTO(Long id, String nom, String specialite) {
}
