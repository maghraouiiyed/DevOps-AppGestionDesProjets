package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;

    @InjectMocks
    ProjetController controller;

    @Test
    void addProjet() {
        when(service.addProjet(any())).thenAnswer(i -> i.getArgument(0));
        Projet p = controller.addProjet(new ProjetDTO(null, "DevOps"));
        assertEquals("DevOps", p.getSujet());
    }

    @Test
    void updateProjet() {
        when(service.updateProjet(any())).thenAnswer(i -> i.getArgument(0));
        Projet p = controller.updateProjet(new ProjetDTO(1L, "CI/CD"));
        assertEquals(1L, p.getId());
    }

    @Test
    void deleteProjet() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void getProjetById() {
        when(service.getProjetById(1L)).thenReturn(new Projet());
        assertNotNull(controller.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet()));
        assertEquals(1, controller.getAllProjets().size());
    }
}
