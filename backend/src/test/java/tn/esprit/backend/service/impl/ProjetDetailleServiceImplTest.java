package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository pdRepo;

    @Mock
    ProjetRepository projetRepo;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    @Test
    void addProjetDetaille() {
        ProjetDetaille pd = new ProjetDetaille();
        when(pdRepo.save(pd)).thenReturn(pd);
        assertSame(pd, service.addProjetDetaille(pd));
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille pd = new ProjetDetaille();
        when(pdRepo.save(pd)).thenReturn(pd);
        assertSame(pd, service.updateProjetDetaille(pd));
    }

    @Test
    void deleteProjetDetaille() {
        service.deleteProjetDetaille(1L);
        verify(pdRepo).deleteById(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille pd = new ProjetDetaille();
        when(pdRepo.findById(1L)).thenReturn(Optional.of(pd));
        assertSame(pd, service.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(pdRepo.findAll()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, service.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(pdRepo.findByProjetId(2L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, service.getProjetDetaillesByProjet(2L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet p = new Projet();
        when(pdRepo.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepo.findById(2L)).thenReturn(Optional.of(p));
        when(pdRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        assertSame(p, service.assignProjetDetailleToProjet(1L, 2L).getProjet());
    }
}
