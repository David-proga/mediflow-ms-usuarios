package com.hospital.pacientes;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.pacientes.model.Paciente;
import com.hospital.pacientes.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// --- REEMPLAZO DIRECTO PARA EVITAR EL BUG DE COMPILACIÓN ---
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc; 

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK) // <-- Forzamos el entorno Mock explícito
@AutoConfigureMockMvc
class PacienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        pacienteRepository.deleteAll();
    }

    @Test
    void deberiaListarPacientesExitosamente() throws Exception {
        mockMvc.perform(get("/api/pacientes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void deberiaCrearUnPacienteCorrectamente() throws Exception {
        Paciente paciente = new Paciente();
        paciente.setNombre("John");
        paciente.setApellido("Doe");
        paciente.setDni("12345678-9");
        paciente.setEmail("john@example.com");
        paciente.setTelefono("+56911111111");

        mockMvc.perform(post("/api/pacientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(paciente)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("John"))
                .andExpect(jsonPath("$.apellido").value("Doe"));
    }
}