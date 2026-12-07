package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Agence;
import tn.esprit.autolocfin.repositories.AgenceRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private AgenceRepository agenceRepository;

    @InjectMocks
    private AgenceServiceImpl agenceService;

    @Test
    void ajouterAgence_enregistreEtRetourneLagence() {
        Agence agence = mock(Agence.class);
        Agence sauvegardee = mock(Agence.class);
        when(agenceRepository.save(agence)).thenReturn(sauvegardee);

        assertSame(sauvegardee, agenceService.ajouterAgence(agence));
        verify(agenceRepository).save(agence);
    }

    @Test
    void supprimerAgence_transmetLeBonIdentifiant() {
        agenceService.supprimerAgence(42L);

        verify(agenceRepository).deleteById(42L);
    }

    @Test
    void modifierAgence_enregistreEtRetourneLagence() {
        Agence agence = mock(Agence.class);
        Agence sauvegardee = mock(Agence.class);
        when(agenceRepository.save(agence)).thenReturn(sauvegardee);

        assertSame(sauvegardee, agenceService.modifierAgence(agence));
        verify(agenceRepository).save(agence);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Agence> agences = List.of(mock(Agence.class));
        when(agenceRepository.findAll()).thenReturn(agences);

        assertSame(agences, agenceService.afficherListe());
        verify(agenceRepository).findAll();
    }

    @Test
    void agenceparId_retourneLagenceTrouvee() {
        Agence agence = mock(Agence.class);
        when(agenceRepository.findById(42L)).thenReturn(Optional.of(agence));

        assertSame(agence, agenceService.AgenceparId(42L));
        verify(agenceRepository).findById(42L);
    }

    @Test
    void agenceparId_retourneNullQuandLagenceEstAbsente() {
        when(agenceRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(agenceService.AgenceparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Agence> agences = List.of(mock(Agence.class));
        List<Agence> sauvegardees = List.of(mock(Agence.class));
        when(agenceRepository.saveAll(agences)).thenReturn(sauvegardees);

        assertSame(sauvegardees, agenceService.ajouterListe(agences));
        verify(agenceRepository).saveAll(agences);
    }
}
