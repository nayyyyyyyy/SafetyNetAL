package com.safetynet.alerts.tests.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.alerts.controller.FirestationController;
import com.safetynet.alerts.model.Firestation;
import com.safetynet.alerts.service.FirestationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FirestationController.class)
class FirestationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("removal")
	@MockBean
    private FirestationService firestationService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldAddFirestation() throws Exception {
        Firestation firestation = new Firestation();

        mockMvc.perform(post("/firestation")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(firestation)))
                .andExpect(status().isOk())
                .andExpect(content().string("Caserne ajoutée."));

        verify(firestationService).addFirestation(any(Firestation.class));
    }

    @Test
    void shouldUpdateFirestation_whenFound() throws Exception {
        Firestation firestation = new Firestation();
        when(firestationService.updateFirestation(any())).thenReturn(true);

        mockMvc.perform(put("/firestation")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(firestation)))
                .andExpect(status().isOk())
                .andExpect(content().string("Mise à jour effectuée."));
    }

    @Test
    void shouldReturnNotFoundMessage_whenUpdateFails() throws Exception {
        Firestation firestation = new Firestation();
        when(firestationService.updateFirestation(any())).thenReturn(false);

        mockMvc.perform(put("/firestation")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(firestation)))
                .andExpect(status().isOk())
                .andExpect(content().string("Adresse non trouvée."));
    }

    @Test
    void shouldDeleteFirestation_whenFound() throws Exception {
        when(firestationService.deleteFirestation("address")).thenReturn(true);

        mockMvc.perform(delete("/firestation")
                .param("address", "address"))
                .andExpect(status().isOk())
                .andExpect(content().string("Suppression effectuée."));
    }

    @Test
    void shouldReturnNotFoundMessage_whenDeleteFails() throws Exception {
        when(firestationService.deleteFirestation("address")).thenReturn(false);

        mockMvc.perform(delete("/firestation")
                .param("address", "address"))
                .andExpect(status().isOk())
                .andExpect(content().string("Adresse non trouvée."));
    }
}
