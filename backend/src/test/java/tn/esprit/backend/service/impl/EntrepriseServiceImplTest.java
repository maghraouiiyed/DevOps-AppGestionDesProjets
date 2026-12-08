package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository repo;

    @InjectMocks
    EntrepriseServiceImpl service;

    @Test
    void addEntreprise() {
        Entreprise e = new Entreprise();
        when(repo.save(e)).thenReturn(e);
        assertSame(e, service.addEntreprise(e));
    }

    @Test
    void updateEntreprise() {
        Entreprise e = new Entreprise();
        when(repo.save(e)).thenReturn(e);
        assertSame(e, service.updateEntreprise(e));
    }

    @Test
    void deleteEntreprise() {
        service.deleteEntreprise(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void getEntrepriseByIdTrouve() {
        Entreprise e = new Entreprise();
        when(repo.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdIntrouvable() {
        when(repo.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(9L));
    }

    @Test
    void getAllEntreprises() {
        when(repo.findAll()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, service.getAllEntreprises().size());
    }
}
