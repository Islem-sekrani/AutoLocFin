package tn.esprit.autolocfin.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.Service.IResevationService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationControllerTest {

    @Mock
    private IResevationService reservationService;

    @InjectMocks
    private ReservationController reservationController;

    @Test
    void ajouterReservation_delegueAuServiceEtRetourneSonResultat() {
        Reservation reservation = mock(Reservation.class);
        Reservation sauvegardee = mock(Reservation.class);
        when(reservationService.ajouterReservation(reservation)).thenReturn(sauvegardee);

        assertSame(sauvegardee, reservationController.ajouterReservation(reservation));
        verify(reservationService).ajouterReservation(reservation);
    }

    @Test
    void supprimerReservation_delegueAuService() {
        reservationController.supprimerReservation(42L);

        verify(reservationService).supprimerReservation(42L);
    }

    @Test
    void modifierReservation_delegueAuServiceEtRetourneSonResultat() {
        Reservation reservation = mock(Reservation.class);
        Reservation sauvegardee = mock(Reservation.class);
        when(reservationService.modifierReservation(reservation)).thenReturn(sauvegardee);

        assertSame(sauvegardee, reservationController.modifierReservation(reservation));
        verify(reservationService).modifierReservation(reservation);
    }

    @Test
    void ajouterListe_delegueAuServiceEtRetourneSonResultat() {
        List<Reservation> reservations = List.of(mock(Reservation.class));
        List<Reservation> sauvegardees = List.of(mock(Reservation.class));
        when(reservationService.ajouterListe(reservations)).thenReturn(sauvegardees);

        assertSame(sauvegardees, reservationController.ajouterListe(reservations));
        verify(reservationService).ajouterListe(reservations);
    }

    @Test
    void afficherListe_delegueAuServiceEtRetourneSonResultat() {
        List<Reservation> reservations = List.of(mock(Reservation.class));
        when(reservationService.afficherListe()).thenReturn(reservations);

        assertSame(reservations, reservationController.afficherListe());
        verify(reservationService).afficherListe();
    }

    @Test
    void reservationparId_delegueAuServiceEtRetourneSonResultat() {
        Reservation reservation = mock(Reservation.class);
        when(reservationService.reservationparId(42L)).thenReturn(reservation);

        assertSame(reservation, reservationController.reservationparId(42L));
        verify(reservationService).reservationparId(42L);
    }

    @Test
    void selectRByDB_delegueAuServiceEtRetourneSonResultat() {
        LocalDate date = LocalDate.of(2026, 12, 10);
        Reservation reservation = mock(Reservation.class);
        when(reservationService.selectRByDB(date)).thenReturn(reservation);

        assertSame(reservation, reservationController.selectRByDB(date));
        verify(reservationService).selectRByDB(date);
    }

    @Test
    void selectByFinEtStatus_delegueTousLesArgumentsAuService() {
        LocalDate debut = LocalDate.of(2026, 12, 10);
        LocalDate fin = LocalDate.of(2026, 12, 15);
        statutReservation statut = statutReservation.CONFIRMEE;
        List<Reservation> reservations = List.of(mock(Reservation.class));
        when(reservationService.selectByFinEtStatus(debut, fin, statut)).thenReturn(reservations);

        assertSame(reservations, reservationController.selectByFinEtStatus(debut, fin, statut));
        verify(reservationService).selectByFinEtStatus(debut, fin, statut);
    }
}
