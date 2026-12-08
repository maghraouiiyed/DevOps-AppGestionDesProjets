package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;

    @InjectMocks
    EquipeController controller;

    @Test
    void addEquipeAvecEntreprise() {
        when(service.addEquipe(any())).thenAnswer(i -> i.getArgument(0));
        Equipe e = controller.addEquipe(new EquipeDTO(null, "Dev", "Java", new EquipeDTO.EntrepriseRef(5L)));
        assertEquals("Dev", e.getNom());
        assertEquals(5L, e.getEntreprise().getId());
    }

    @Test
    void addEquipeSansEntreprise() {
        when(service.addEquipe(any())).thenAnswer(i -> i.getArgument(0));
        Equipe e = controller.addEquipe(new EquipeDTO(null, "Dev", "Java", null));
        assertNull(e.getEntreprise());
    }

    @Test
    void updateEquipe() {
        when(service.updateEquipe(any())).thenAnswer(i -> i.getArgument(0));
        Equipe e = controller.updateEquipe(new EquipeDTO(1L, "Ops", "Docker", new EquipeDTO.EntrepriseRef(null)));
        assertEquals(1L, e.getId());
        assertNull(e.getEntreprise());
    }

    @Test
    void deleteEquipe() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() {
        when(service.getEquipeById(1L)).thenReturn(new Equipe());
        assertNotNull(controller.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntreprise() {
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(new Equipe());
        assertNotNull(controller.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToProjet() {
        when(service.assignEquipeToProjet(1L, 2L)).thenReturn(new Equipe());
        assertNotNull(controller.assignEquipeToProjet(1L, 2L));
    }
}
