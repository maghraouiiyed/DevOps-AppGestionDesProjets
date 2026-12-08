package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void addProjetDetaille() {
        when(service.addProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        ProjetDetaille pd = controller.addProjetDetaille(
                new ProjetDetailleDTO(null, "Desc", "Java", 1000.0, LocalDate.of(2026, 1, 1)));
        assertEquals("Java", pd.getTechnologie());
        assertEquals(1000.0, pd.getCoutProvisoire());
    }

    @Test
    void updateProjetDetaille() {
        when(service.updateProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        ProjetDetaille pd = controller.updateProjetDetaille(
                new ProjetDetailleDTO(1L, "Desc", "Angular", 500.0, LocalDate.of(2026, 2, 1)));
        assertEquals(1L, pd.getId());
    }

    @Test
    void deleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() {
        when(service.getProjetDetailleById(1L)).thenReturn(new ProjetDetaille());
        assertNotNull(controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(service.getProjetDetaillesByProjet(2L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(2L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(new ProjetDetaille());
        assertNotNull(controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
