package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepo;

    @Mock
    EntrepriseRepository entrepriseRepo;

    @Mock
    ProjetRepository projetRepo;

    @InjectMocks
    EquipeServiceImpl service;

    @Test
    void addEquipe() {
        Equipe e = new Equipe();
        when(equipeRepo.save(e)).thenReturn(e);
        assertSame(e, service.addEquipe(e));
    }

    @Test
    void updateEquipe() {
        Equipe e = new Equipe();
        when(equipeRepo.save(e)).thenReturn(e);
        assertSame(e, service.updateEquipe(e));
    }

    @Test
    void deleteEquipe() {
        service.deleteEquipe(1L);
        verify(equipeRepo).deleteById(1L);
    }

    @Test
    void getEquipeById() {
        Equipe e = new Equipe();
        when(equipeRepo.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        when(equipeRepo.findAll()).thenReturn(List.of(new Equipe()));
        assertEquals(1, service.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(equipeRepo.findByEntrepriseId(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, service.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe e = new Equipe();
        Entreprise ent = new Entreprise();
        when(equipeRepo.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepo.findById(5L)).thenReturn(Optional.of(ent));
        when(equipeRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        assertSame(ent, service.assignEquipeToEntreprise(1L, 5L).getEntreprise());
    }

    @Test
    void assignEquipeToProjet() {
        Equipe e = new Equipe();
        Projet p = new Projet();
        when(equipeRepo.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepo.findById(2L)).thenReturn(Optional.of(p));
        when(equipeRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        assertTrue(service.assignEquipeToProjet(1L, 2L).getProjets().contains(p));
    }
}
