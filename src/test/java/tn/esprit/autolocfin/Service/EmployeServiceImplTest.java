package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Employe;
import tn.esprit.autolocfin.repositories.EmployeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private EmployeRepository employeRepository;

    @InjectMocks
    private EmployeServiceImpl employeService;

    @Test
    void ajouterEmploye_enregistreEtRetourneLemploye() {
        Employe employe = mock(Employe.class);
        Employe sauvegarde = mock(Employe.class);
        when(employeRepository.save(employe)).thenReturn(sauvegarde);

        assertSame(sauvegarde, employeService.ajouterEmploye(employe));
        verify(employeRepository).save(employe);
    }

    @Test
    void supprimerEmploye_transmetLeBonIdentifiant() {
        employeService.supprimerEmploye(42L);

        verify(employeRepository).deleteById(42L);
    }

    @Test
    void modifierEmploye_enregistreEtRetourneLemploye() {
        Employe employe = mock(Employe.class);
        Employe sauvegarde = mock(Employe.class);
        when(employeRepository.save(employe)).thenReturn(sauvegarde);

        assertSame(sauvegarde, employeService.modifierEmploye(employe));
        verify(employeRepository).save(employe);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Employe> employes = List.of(mock(Employe.class));
        when(employeRepository.findAll()).thenReturn(employes);

        assertSame(employes, employeService.afficherListe());
        verify(employeRepository).findAll();
    }

    @Test
    void employeparId_retourneLemployeTrouve() {
        Employe employe = mock(Employe.class);
        when(employeRepository.findById(42L)).thenReturn(Optional.of(employe));

        assertSame(employe, employeService.EmployeparId(42L));
        verify(employeRepository).findById(42L);
    }

    @Test
    void employeparId_retourneNullQuandLemployeEstAbsent() {
        when(employeRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(employeService.EmployeparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Employe> employes = List.of(mock(Employe.class));
        List<Employe> sauvegardes = List.of(mock(Employe.class));
        when(employeRepository.saveAll(employes)).thenReturn(sauvegardes);

        assertSame(sauvegardes, employeService.ajouterListe(employes));
        verify(employeRepository).saveAll(employes);
    }
}
