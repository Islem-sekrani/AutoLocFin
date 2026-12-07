package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Paiement;
import tn.esprit.autolocfin.repositories.PaiementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private PaiementRepository paiementRepository;

    @InjectMocks
    private PaiementServiceImpl paiementService;

    @Test
    void ajouterPaiement_enregistreEtRetourneLePaiement() {
        Paiement paiement = mock(Paiement.class);
        Paiement sauvegarde = mock(Paiement.class);
        when(paiementRepository.save(paiement)).thenReturn(sauvegarde);

        assertSame(sauvegarde, paiementService.ajouterPaiement(paiement));
        verify(paiementRepository).save(paiement);
    }

    @Test
    void supprimerPaiement_transmetLeBonIdentifiant() {
        paiementService.supprimerPaiement(42L);

        verify(paiementRepository).deleteById(42L);
    }

    @Test
    void modifierPaiement_enregistreEtRetourneLePaiement() {
        Paiement paiement = mock(Paiement.class);
        Paiement sauvegarde = mock(Paiement.class);
        when(paiementRepository.save(paiement)).thenReturn(sauvegarde);

        assertSame(sauvegarde, paiementService.modifierPaiement(paiement));
        verify(paiementRepository).save(paiement);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Paiement> paiements = List.of(mock(Paiement.class));
        when(paiementRepository.findAll()).thenReturn(paiements);

        assertSame(paiements, paiementService.afficherListe());
        verify(paiementRepository).findAll();
    }

    @Test
    void paiementparId_retourneLePaiementTrouve() {
        Paiement paiement = mock(Paiement.class);
        when(paiementRepository.findById(42L)).thenReturn(Optional.of(paiement));

        assertSame(paiement, paiementService.PaiementparId(42L));
        verify(paiementRepository).findById(42L);
    }

    @Test
    void paiementparId_retourneNullQuandLePaiementEstAbsent() {
        when(paiementRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(paiementService.PaiementparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Paiement> paiements = List.of(mock(Paiement.class));
        List<Paiement> sauvegardes = List.of(mock(Paiement.class));
        when(paiementRepository.saveAll(paiements)).thenReturn(sauvegardes);

        assertSame(sauvegardes, paiementService.ajouterListe(paiements));
        verify(paiementRepository).saveAll(paiements);
    }
}
