package tn.esprit.backend.dto;

/**
 * Objet de transfert (DTO) utilisé pour recevoir une entreprise depuis l'API,
 * au lieu d'exposer directement l'entité JPA.
 */
public record EntrepriseDTO(Long id, String nom, String adresse) {
}
