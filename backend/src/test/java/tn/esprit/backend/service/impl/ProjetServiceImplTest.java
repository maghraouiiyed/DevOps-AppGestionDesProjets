package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository repo;

    @InjectMocks
    ProjetServiceImpl service;

    @Test
    void addProjet() {
        Projet p = new Projet();
        when(repo.save(p)).thenReturn(p);
        assertSame(p, service.addProjet(p));
    }

    @Test
    void updateProjet() {
        Projet p = new Projet();
        when(repo.save(p)).thenReturn(p);
        assertSame(p, service.updateProjet(p));
    }

    @Test
    void deleteProjet() {
        service.deleteProjet(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void getProjetById() {
        Projet p = new Projet();
        when(repo.findById(1L)).thenReturn(Optional.of(p));
        assertSame(p, service.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        when(repo.findAll()).thenReturn(List.of(new Projet()));
        assertEquals(1, service.getAllProjets().size());
    }
}
