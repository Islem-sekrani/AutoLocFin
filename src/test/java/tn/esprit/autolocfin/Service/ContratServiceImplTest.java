package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Contrat;
import tn.esprit.autolocfin.repositories.ContratRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContratServiceImplTest {

    @Mock
    private ContratRepository contratRepository;

    @InjectMocks
    private ContratServiceImpl contratService;

    @Test
    void ajouterContrat_enregistreEtRetourneLeContrat() {
        Contrat contrat = mock(Contrat.class);
        Contrat sauvegarde = mock(Contrat.class);
        when(contratRepository.save(contrat)).thenReturn(sauvegarde);

        assertSame(sauvegarde, contratService.ajouterContrat(contrat));
        verify(contratRepository).save(contrat);
    }

    @Test
    void supprimerContrat_transmetLeBonIdentifiant() {
        contratService.supprimerContrat(42L);

        verify(contratRepository).deleteById(42L);
    }

    @Test
    void modifierContrat_enregistreEtRetourneLeContrat() {
        Contrat contrat = mock(Contrat.class);
        Contrat sauvegarde = mock(Contrat.class);
        when(contratRepository.save(contrat)).thenReturn(sauvegarde);

        assertSame(sauvegarde, contratService.modifierContrat(contrat));
        verify(contratRepository).save(contrat);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Contrat> contrats = List.of(mock(Contrat.class));
        when(contratRepository.findAll()).thenReturn(contrats);

        assertSame(contrats, contratService.afficherListe());
        verify(contratRepository).findAll();
    }

    @Test
    void contratparId_retourneLeContratTrouve() {
        Contrat contrat = mock(Contrat.class);
        when(contratRepository.findById(42L)).thenReturn(Optional.of(contrat));

        assertSame(contrat, contratService.ContratparId(42L));
        verify(contratRepository).findById(42L);
    }

    @Test
    void contratparId_retourneNullQuandLeContratEstAbsent() {
        when(contratRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(contratService.ContratparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Contrat> contrats = List.of(mock(Contrat.class));
        List<Contrat> sauvegardes = List.of(mock(Contrat.class));
        when(contratRepository.saveAll(contrats)).thenReturn(sauvegardes);

        assertSame(sauvegardes, contratService.ajouterListe(contrats));
        verify(contratRepository).saveAll(contrats);
    }

    @Test
    void ajoutContrat_retourneNullSansAccederAuRepository() {
        Contrat contrat = mock(Contrat.class);

        assertNull(contratService.ajoutContrat(contrat, LocalDate.of(2026, 12, 10)));
        verifyNoInteractions(contratRepository);
    }
}
