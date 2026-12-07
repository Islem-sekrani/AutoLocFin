package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Contrat;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.repositories.ContratRepository;
import tn.esprit.autolocfin.repositories.ReservationRepository;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private ContratRepository contratRepository;

    @InjectMocks
    private ReservationServiceImpl reservationService;

    @Test
    void ajouterReservationEnregistreEtRetourneLaReservation() {
        Reservation reservation = new Reservation(
                null,
                LocalDate.of(2026, 12, 10),
                LocalDate.of(2026, 12, 15),
                statutReservation.EN_ATTENTE
        );
        Reservation reservationEnregistree = new Reservation(
                1L,
                reservation.getDateDebut(),
                reservation.getDateFin(),
                reservation.getStatut()
        );
        when(reservationRepository.save(reservation)).thenReturn(reservationEnregistree);

        Reservation resultat = reservationService.ajouterReservation(reservation);

        assertSame(reservationEnregistree, resultat);
        verify(reservationRepository).save(reservation);
        verifyNoInteractions(contratRepository);
    }

    @Test
    void supprimerReservation_transmetLeBonIdentifiantAuRepository() {
        reservationService.supprimerReservation(42L);

        verify(reservationRepository).deleteById(42L);
    }

    @Test
    void modifierReservation_renvoieLaReservationSauvegardee() {
        Reservation reservation = mock(Reservation.class);
        Reservation sauvegardee = mock(Reservation.class);
        when(reservationRepository.save(reservation)).thenReturn(sauvegardee);

        Reservation resultat = reservationService.modifierReservation(reservation);

        assertSame(sauvegardee, resultat);
    }

    @Test
    void reservationparId_renvoieLaReservationTrouvee() {
        Reservation reservation = mock(Reservation.class);
        when(reservationRepository.findById(42L)).thenReturn(Optional.of(reservation));

        assertSame(reservation, reservationService.reservationparId(42L));
    }

    @Test
    void reservationparId_renvoieNullSiLaReservationEstAbsente() {
        when(reservationRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(reservationService.reservationparId(42L));
    }

    @Test
    void ajouterContrat_associeLaReservationTrouveeParDate() {
        LocalDate debut = LocalDate.of(2026, 12, 10);
        Contrat contrat = mock(Contrat.class);
        Reservation reservation = mock(Reservation.class);
        when(contratRepository.save(contrat)).thenReturn(contrat);
        when(reservationRepository.findByDateDebut(debut)).thenReturn(reservation);

        Contrat resultat = reservationService.ajouterContrat(contrat, debut);

        assertSame(contrat, resultat);
        verify(contrat).setReservation(reservation);
    }
    @Test
    void afficherListe_renvoieLesReservationsDuRepository() {
        List<Reservation> reservations = List.of(mock(Reservation.class));
        when(reservationRepository.findAll()).thenReturn(reservations);

        assertSame(reservations, reservationService.afficherListe());
    }

    @Test
    void ajouterListe_renvoieLesReservationsSauvegardees() {
        List<Reservation> reservations = List.of(mock(Reservation.class));
        List<Reservation> sauvegardees = List.of(mock(Reservation.class));
        when(reservationRepository.saveAll(reservations)).thenReturn(sauvegardees);

        assertSame(sauvegardees, reservationService.ajouterListe(reservations));
    }

    @Test
    void selectRByDB_renvoieLaReservationPourLaDateDemandee() {
        LocalDate date = LocalDate.of(2026, 12, 10);
        Reservation reservation = mock(Reservation.class);
        when(reservationRepository.findByDateDebutGreaterThan(date))
                .thenReturn(reservation);

        assertSame(reservation, reservationService.selectRByDB(date));
    }

    @Test
    void selectByFinEtStatus_renvoieLesReservationsPourLaPeriodeEtLeStatut() {
        LocalDate debut = LocalDate.of(2026, 12, 10);
        LocalDate fin = LocalDate.of(2026, 12, 15);
        statutReservation statut = statutReservation.EN_ATTENTE;
        List<Reservation> reservations = List.of(mock(Reservation.class));
        when(reservationRepository.findByDateFinBetweenAndStatut(debut, fin, statut))
                .thenReturn(reservations);

        assertSame(reservations, reservationService.selectByFinEtStatus(debut, fin, statut));
    }
}