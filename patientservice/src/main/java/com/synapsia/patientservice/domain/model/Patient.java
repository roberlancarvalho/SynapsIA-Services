package com.synapsia.patientservice.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Representa o Agregado Paciente (Patient Aggregate).
 * Modelo "achatado" (flattened) baseado nos campos essenciais do HL7/FHIR Patient Resource.
 */
@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    @Size(min = 11, max = 11)
    private String primaryIdentifier;

    @Column(nullable = false)
    private String givenName; // Nome

    @Column(nullable = false)
    private String familyName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    // FHIR: Patient.birthDate
    @Column(nullable = false)
    @PastOrPresent
    private LocalDate birthDate;

    @Email
    @Column(unique = true)
    private String email;

    @Column
    private String phone;
}