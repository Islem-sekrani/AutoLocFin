package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Vehicule;
import tn.esprit.autolocfin.repositories.VehiculeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private VehiculeRepository vehiculeRepository;

    @InjectMocks
    private VehiculeServiceImpl vehiculeService;

    @Test
    void ajouterVehicule_enregistreEtRetourneLeVehicule() {
        Vehicule vehicule = mock(Vehicule.class);
        Vehicule sauvegarde = mock(Vehicule.class);
        when(vehiculeRepository.save(vehicule)).thenReturn(sauvegarde);

        assertSame(sauvegarde, vehiculeService.ajouterVehicule(vehicule));
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    void supprimerVehicule_transmetLeBonIdentifiant() {
        vehiculeService.supprimerVehicule(42L);

        verify(vehiculeRepository).deleteById(42L);
    }

    @Test
    void modifierVehicule_enregistreEtRetourneLeVehicule() {
        Vehicule vehicule = mock(Vehicule.class);
        Vehicule sauvegarde = mock(Vehicule.class);
        when(vehiculeRepository.save(vehicule)).thenReturn(sauvegarde);

        assertSame(sauvegarde, vehiculeService.modifierVehicule(vehicule));
        verify(vehiculeRepository).save(vehicule);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Vehicule> vehicules = List.of(mock(Vehicule.class));
        when(vehiculeRepository.findAll()).thenReturn(vehicules);

        assertSame(vehicules, vehiculeService.afficherListe());
        verify(vehiculeRepository).findAll();
    }

    @Test
    void vehiculeparId_retourneLeVehiculeTrouve() {
        Vehicule vehicule = mock(Vehicule.class);
        when(vehiculeRepository.findById(42L)).thenReturn(Optional.of(vehicule));

        assertSame(vehicule, vehiculeService.VehiculeparId(42L));
        verify(vehiculeRepository).findById(42L);
    }

    @Test
    void vehiculeparId_retourneNullQuandLeVehiculeEstAbsent() {
        when(vehiculeRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(vehiculeService.VehiculeparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Vehicule> vehicules = List.of(mock(Vehicule.class));
        List<Vehicule> sauvegardes = List.of(mock(Vehicule.class));
        when(vehiculeRepository.saveAll(vehicules)).thenReturn(sauvegardes);

        assertSame(sauvegardes, vehiculeService.ajouterListe(vehicules));
        verify(vehiculeRepository).saveAll(vehicules);
    }
}
