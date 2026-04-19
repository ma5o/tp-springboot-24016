package com.supnum.tp.dto;

import jakarta.validation.constraints.*;

/**
 * DTO (Data Transfer Object) pour l'étudiant.
 * Sépare la couche API de la couche entité/base de données.
 * Évite d'exposer directement l'entité JPA.
 */
public class StudentDTO {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 50, message = "Le nom doit avoir entre 2 et 50 caractères")
    private String name;

    @Email(message = "L'email doit être valide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;

    // ========== Constructeurs ==========

    public StudentDTO() {}

    public StudentDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // ========== Getters & Setters ==========

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
