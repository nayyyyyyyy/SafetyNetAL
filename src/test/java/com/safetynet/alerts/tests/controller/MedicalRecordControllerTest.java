package com.safetynet.alerts.tests.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.alerts.controller.MedicalRecordController;
import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.service.MedicalRecordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MedicalRecordController.class)
class MedicalRecordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("removal")
	@MockBean
    private MedicalRecordService medicalRecordService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldAddMedicalRecord() throws Exception {
        MedicalRecord record = new MedicalRecord();

        mockMvc.perform(post("/medicalRecord")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(record)))
                .andExpect(status().isOk())
                .andExpect(content().string("Dossier médical ajouté."));

        verify(medicalRecordService).addMedicalRecord(any());
    }

    @Test
    void shouldUpdateMedicalRecord_whenFound() throws Exception {
        when(medicalRecordService.updateMedicalRecord(any())).thenReturn(true);

        mockMvc.perform(put("/medicalRecord")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new MedicalRecord())))
                .andExpect(status().isOk())
                .andExpect(content().string("Dossier médical mis à jour."));
    }

    @Test
    void shouldReturnNotFoundMessage_whenUpdateFails() throws Exception {
        when(medicalRecordService.updateMedicalRecord(any())).thenReturn(false);

        mockMvc.perform(put("/medicalRecord")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new MedicalRecord())))
                .andExpect(status().isOk())
                .andExpect(content().string("Dossier médical introuvable."));
    }

    @Test
    void shouldDeleteMedicalRecord_whenFound() throws Exception {
        when(medicalRecordService.deleteMedicalRecord("John", "Doe")).thenReturn(true);

        mockMvc.perform(delete("/medicalRecord")
                .param("firstName", "John")
                .param("lastName", "Doe"))
                .andExpect(status().isOk())
                .andExpect(content().string("Dossier médical supprimé."));
    }

    @Test
    void shouldReturnNotFoundMessage_whenDeleteFails() throws Exception {
        when(medicalRecordService.deleteMedicalRecord("John", "Doe")).thenReturn(false);

        mockMvc.perform(delete("/medicalRecord")
                .param("firstName", "John")
                .param("lastName", "Doe"))
                .andExpect(status().isOk())
                .andExpect(content().string("Dossier médical introuvable."));
    }
}
