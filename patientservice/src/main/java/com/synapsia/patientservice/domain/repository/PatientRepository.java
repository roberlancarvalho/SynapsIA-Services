package com.synapsia.patientservice.domain.repository;

import com.synapsia.patientservice.domain.model.Patient;

import java.util.Optional;
import java.util.UUID;

/**
 * Interface (Contrato) do Repositório de Pacientes, definido na camada de Domínio.
 * Define as operações de persistência necessárias para o Agregado Patient.
 */
public interface PatientRepository {

    /**
     * Salva ou atualiza um paciente.
     *
     * @param patient A entidade paciente.
     * @return A entidade salva.
     */
    Patient save(Patient patient);

    /**
     * Busca um paciente pelo seu ID único.
     *
     * @param id O UUID do paciente.
     * @return Um Optional contendo o paciente, se encontrado.
     */
    Optional<Patient> findById(UUID id);

    /**
     * Busca um paciente pelo seu identificador principal (ex: CPF).
     *
     * @param identifier O identificador.
     * @return Um Optional contendo o paciente, se encontrado.
     */
    Optional<Patient> findByPrimaryIdentifier(String identifier);

    // Outros métodos de busca necessários para o domínio (ex: findByEmail)
    Optional<Patient> findByEmail(String email);
}