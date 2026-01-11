package com.safetynet.alerts.tests.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.alerts.controller.PersonController;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.service.PersonService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PersonController.class)
class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("removal")
	@MockBean
    private PersonService personService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldAddPerson() throws Exception {
        Person person = new Person();

        mockMvc.perform(post("/person")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(person)))
                .andExpect(status().isOk())
                .andExpect(content().string("Personne ajoutée avec succès."));

        verify(personService).addPerson(any());
    }

    @Test
    void shouldUpdatePerson_whenFound() throws Exception {
        when(personService.updatePerson(any())).thenReturn(true);

        mockMvc.perform(put("/person")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new Person())))
                .andExpect(status().isOk())
                .andExpect(content().string("Personne mise à jour avec succès."));
    }

    @Test
    void shouldReturnNotFoundMessage_whenUpdateFails() throws Exception {
        when(personService.updatePerson(any())).thenReturn(false);

        mockMvc.perform(put("/person")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new Person())))
                .andExpect(status().isOk())
                .andExpect(content().string("Personne introuvable."));
    }

    @Test
    void shouldDeletePerson_whenFound() throws Exception {
        when(personService.deletePerson("John", "Doe")).thenReturn(true);

        mockMvc.perform(delete("/person")
                .param("firstName", "John")
                .param("lastName", "Doe"))
                .andExpect(status().isOk())
                .andExpect(content().string("Personne supprimée avec succès."));
    }

    @Test
    void shouldReturnNotFoundMessage_whenDeleteFails() throws Exception {
        when(personService.deletePerson("John", "Doe")).thenReturn(false);

        mockMvc.perform(delete("/person")
                .param("firstName", "John")
                .param("lastName", "Doe"))
                .andExpect(status().isOk())
                .andExpect(content().string("Personne introuvable."));
    }
}
