package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Maintenance;
import tn.esprit.autolocfin.repositories.MaintenanceRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MaintenanceServiceImplTest {

    @Mock
    private MaintenanceRepository maintenanceRepository;

    @InjectMocks
    private MaintenanceServiceImpl maintenanceService;

    @Test
    void ajouterMaintenance_enregistreEtRetourneLaMaintenance() {
        Maintenance maintenance = mock(Maintenance.class);
        Maintenance sauvegardee = mock(Maintenance.class);
        when(maintenanceRepository.save(maintenance)).thenReturn(sauvegardee);

        assertSame(sauvegardee, maintenanceService.ajouterMaintenance(maintenance));
        verify(maintenanceRepository).save(maintenance);
    }

    @Test
    void supprimerMaintenance_transmetLeBonIdentifiant() {
        maintenanceService.supprimerMaintenance(42L);

        verify(maintenanceRepository).deleteById(42L);
    }

    @Test
    void modifierMaintenance_enregistreEtRetourneLaMaintenance() {
        Maintenance maintenance = mock(Maintenance.class);
        Maintenance sauvegardee = mock(Maintenance.class);
        when(maintenanceRepository.save(maintenance)).thenReturn(sauvegardee);

        assertSame(sauvegardee, maintenanceService.modifierMaintenance(maintenance));
        verify(maintenanceRepository).save(maintenance);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Maintenance> maintenances = List.of(mock(Maintenance.class));
        when(maintenanceRepository.findAll()).thenReturn(maintenances);

        assertSame(maintenances, maintenanceService.afficherListe());
        verify(maintenanceRepository).findAll();
    }

    @Test
    void maintenanceparId_retourneLaMaintenanceTrouvee() {
        Maintenance maintenance = mock(Maintenance.class);
        when(maintenanceRepository.findById(42L)).thenReturn(Optional.of(maintenance));

        assertSame(maintenance, maintenanceService.MaintenanceparId(42L));
        verify(maintenanceRepository).findById(42L);
    }

    @Test
    void maintenanceparId_retourneNullQuandLaMaintenanceEstAbsente() {
        when(maintenanceRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(maintenanceService.MaintenanceparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Maintenance> maintenances = List.of(mock(Maintenance.class));
        List<Maintenance> sauvegardees = List.of(mock(Maintenance.class));
        when(maintenanceRepository.saveAll(maintenances)).thenReturn(sauvegardees);

        assertSame(sauvegardees, maintenanceService.ajouterListe(maintenances));
        verify(maintenanceRepository).saveAll(maintenances);
    }
}
