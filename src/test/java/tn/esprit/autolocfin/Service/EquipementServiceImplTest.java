package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Equipement;
import tn.esprit.autolocfin.repositories.EquipementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipementServiceImplTest {

    @Mock
    private EquipementRepository equipementRepository;

    @InjectMocks
    private EquipementServiceImpl equipementService;

    @Test
    void ajouterEquipement_enregistreEtRetourneLequipement() {
        Equipement equipement = mock(Equipement.class);
        Equipement sauvegarde = mock(Equipement.class);
        when(equipementRepository.save(equipement)).thenReturn(sauvegarde);

        assertSame(sauvegarde, equipementService.ajouterEquipement(equipement));
        verify(equipementRepository).save(equipement);
    }

    @Test
    void supprimerEquipement_transmetLeBonIdentifiant() {
        equipementService.supprimerEquipement(42L);

        verify(equipementRepository).deleteById(42L);
    }

    @Test
    void modifierEquipement_enregistreEtRetourneLequipement() {
        Equipement equipement = mock(Equipement.class);
        Equipement sauvegarde = mock(Equipement.class);
        when(equipementRepository.save(equipement)).thenReturn(sauvegarde);

        assertSame(sauvegarde, equipementService.modifierEquipement(equipement));
        verify(equipementRepository).save(equipement);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Equipement> equipements = List.of(mock(Equipement.class));
        when(equipementRepository.findAll()).thenReturn(equipements);

        assertSame(equipements, equipementService.afficherListe());
        verify(equipementRepository).findAll();
    }

    @Test
    void equipementparId_retourneLequipementTrouve() {
        Equipement equipement = mock(Equipement.class);
        when(equipementRepository.findById(42L)).thenReturn(Optional.of(equipement));

        assertSame(equipement, equipementService.EquipementparId(42L));
        verify(equipementRepository).findById(42L);
    }

    @Test
    void equipementparId_retourneNullQuandLequipementEstAbsent() {
        when(equipementRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(equipementService.EquipementparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Equipement> equipements = List.of(mock(Equipement.class));
        List<Equipement> sauvegardes = List.of(mock(Equipement.class));
        when(equipementRepository.saveAll(equipements)).thenReturn(sauvegardes);

        assertSame(sauvegardes, equipementService.ajouterListe(equipements));
        verify(equipementRepository).saveAll(equipements);
    }
}
