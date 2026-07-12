package com.hospital.pacientes.controller;

import com.hospital.pacientes.model.Paciente;
import com.hospital.pacientes.repository.PacienteRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
@Tag(name = "Pacientes", description = "Endpoints para la gestión de pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository pacienteRepository;

    @PostMapping
    @Operation(summary = "Registrar un nuevo paciente")
    public ResponseEntity<?> crearPaciente(@RequestBody Paciente paciente) {
        if (pacienteRepository.findByDni(paciente.getDni()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Ya existe un paciente registrado con ese DNI.");
        }
        Paciente guardado = pacienteRepository.save(paciente);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping
    @Operation(summary = "Obtener la lista de todos los pacientes")
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    // --- NUEVO: MODIFICAR ---
    @PutMapping("/{id}")
    @Operation(summary = "Modificar un paciente existente")
    public ResponseEntity<?> actualizarPaciente(@PathVariable UUID id, @RequestBody Paciente pacienteDetalles) {
        java.util.Optional<Paciente> pacienteOpt = pacienteRepository.findById(id);
    
        if (pacienteOpt.isPresent()) {
            Paciente pacienteExistente = pacienteOpt.get();
        
        // Actualizamos los campos
            pacienteExistente.setNombre(pacienteDetalles.getNombre());
            pacienteExistente.setApellido(pacienteDetalles.getApellido());
            pacienteExistente.setDni(pacienteDetalles.getDni());
            pacienteExistente.setEmail(pacienteDetalles.getEmail());
            pacienteExistente.setTelefono(pacienteDetalles.getTelefono());
        
            Paciente actualizado = pacienteRepository.save(pacienteExistente);
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Error: No se encontró el paciente con el ID proporcionado.");
        }
    }

    // --- NUEVO: BORRAR ---
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un paciente por su ID")
    public ResponseEntity<?> eliminarPaciente(@PathVariable UUID id) {
        if (!pacienteRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: No se encontró el paciente con el ID proporcionado.");
        }
        pacienteRepository.deleteById(id);
        return ResponseEntity.ok("Paciente eliminado correctamente de la base de datos.");
    }
}