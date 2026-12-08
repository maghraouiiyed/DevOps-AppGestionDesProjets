package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void addEntreprise() {
        when(service.addEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        Entreprise e = controller.addEntreprise(new EntrepriseDTO(null, "Esprit", "Tunis"));
        assertEquals("Esprit", e.getNom());
        assertEquals("Tunis", e.getAdresse());
    }

    @Test
    void updateEntreprise() {
        when(service.updateEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        Entreprise e = controller.updateEntreprise(new EntrepriseDTO(1L, "Esprit", "Ariana"));
        assertEquals(1L, e.getId());
        assertEquals("Ariana", e.getAdresse());
    }

    @Test
    void deleteEntreprise() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() {
        when(service.getEntrepriseById(1L)).thenReturn(new Entreprise());
        assertNotNull(controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
