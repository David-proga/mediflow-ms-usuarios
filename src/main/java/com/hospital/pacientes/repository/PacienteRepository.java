package com.hospital.pacientes.repository;

import com.hospital.pacientes.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, UUID> {
    // Spring autogenera la consulta SQL para buscar por DNI
    Optional<Paciente> findByDni(String dni);
}