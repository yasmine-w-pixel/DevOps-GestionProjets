package tn.esprit.backend.dto;

/**
 * Objet de transfert (DTO) utilisé pour recevoir un projet depuis l'API,
 * au lieu d'exposer directement l'entité JPA.
 */
public record ProjetDTO(Long id, String sujet) {
}
