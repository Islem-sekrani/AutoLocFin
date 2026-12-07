package tn.esprit.autolocfin.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.Service.IResevationService;
import tn.esprit.autolocfin.controllers.dto.ReservationCreateRequest;
import tn.esprit.autolocfin.controllers.dto.ReservationUpdateRequest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ReservationControllerTest {

    @Mock
    private IResevationService reservationService;

    @InjectMocks
    private ReservationController reservationController;

    @Captor
    private ArgumentCaptor<Reservation> reservationCaptor;

    @Captor
    private ArgumentCaptor<List<Reservation>> reservationsCaptor;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(reservationController).build();
    }

    @Test
    void ajouterReservation_delegueAuServiceEtRetourneSonResultat() {
        LocalDate dateDebut = LocalDate.of(2026, 12, 10);
        LocalDate dateFin = LocalDate.of(2026, 12, 15);
        ReservationCreateRequest request = new ReservationCreateRequest(
                dateDebut, dateFin, statutReservation.EN_ATTENTE);
        Reservation sauvegardee = mock(Reservation.class);
        when(reservationService.ajouterReservation(any(Reservation.class))).thenReturn(sauvegardee);

        assertSame(sauvegardee, reservationController.ajouterReservation(request));
        verify(reservationService).ajouterReservation(reservationCaptor.capture());

        Reservation transmise = reservationCaptor.getValue();
        assertAll(
                () -> assertNull(transmise.getIdReservation()),
                () -> assertEquals(dateDebut, transmise.getDateDebut()),
                () -> assertEquals(dateFin, transmise.getDateFin()),
                () -> assertEquals(statutReservation.EN_ATTENTE, transmise.getStatut()),
                () -> assertNull(transmise.getClient()),
                () -> assertNull(transmise.getVehicule()),
                () -> assertNull(transmise.getContrat()));
    }

    @Test
    void supprimerReservation_delegueAuService() {
        reservationController.supprimerReservation(42L);

        verify(reservationService).supprimerReservation(42L);
    }

    @Test
    void modifierReservation_delegueAuServiceEtRetourneSonResultat() {
        LocalDate dateDebut = LocalDate.of(2026, 12, 11);
        LocalDate dateFin = LocalDate.of(2026, 12, 16);
        ReservationUpdateRequest request = new ReservationUpdateRequest(
                42L, dateDebut, dateFin, statutReservation.CONFIRMEE);
        Reservation sauvegardee = mock(Reservation.class);
        when(reservationService.modifierReservation(any(Reservation.class))).thenReturn(sauvegardee);

        assertSame(sauvegardee, reservationController.modifierReservation(request));
        verify(reservationService).modifierReservation(reservationCaptor.capture());

        Reservation transmise = reservationCaptor.getValue();
        assertAll(
                () -> assertEquals(42L, transmise.getIdReservation()),
                () -> assertEquals(dateDebut, transmise.getDateDebut()),
                () -> assertEquals(dateFin, transmise.getDateFin()),
                () -> assertEquals(statutReservation.CONFIRMEE, transmise.getStatut()),
                () -> assertNull(transmise.getClient()),
                () -> assertNull(transmise.getVehicule()),
                () -> assertNull(transmise.getContrat()));
    }

    @Test
    void ajouterListe_delegueAuServiceEtRetourneSonResultat() {
        ReservationCreateRequest premiere = new ReservationCreateRequest(
                LocalDate.of(2026, 12, 10),
                LocalDate.of(2026, 12, 15),
                statutReservation.EN_ATTENTE);
        ReservationCreateRequest seconde = new ReservationCreateRequest(
                LocalDate.of(2027, 1, 5),
                LocalDate.of(2027, 1, 8),
                statutReservation.CONFIRMEE);
        List<Reservation> sauvegardees = List.of(mock(Reservation.class));
        when(reservationService.ajouterListe(anyList())).thenReturn(sauvegardees);

        assertSame(sauvegardees, reservationController.ajouterListe(List.of(premiere, seconde)));
        verify(reservationService).ajouterListe(reservationsCaptor.capture());

        List<Reservation> transmises = reservationsCaptor.getValue();
        assertAll(
                () -> assertEquals(2, transmises.size()),
                () -> assertNull(transmises.get(0).getIdReservation()),
                () -> assertEquals(premiere.dateDebut(), transmises.get(0).getDateDebut()),
                () -> assertEquals(premiere.dateFin(), transmises.get(0).getDateFin()),
                () -> assertEquals(premiere.statut(), transmises.get(0).getStatut()),
                () -> assertNull(transmises.get(1).getIdReservation()),
                () -> assertEquals(seconde.dateDebut(), transmises.get(1).getDateDebut()),
                () -> assertEquals(seconde.dateFin(), transmises.get(1).getDateFin()),
                () -> assertEquals(seconde.statut(), transmises.get(1).getStatut()));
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

    @Test
    void selectByFinEtStatus_lieLesTroisVariablesDepuisLUrl() throws Exception {
        LocalDate debut = LocalDate.of(2026, 12, 10);
        LocalDate fin = LocalDate.of(2026, 12, 15);
        when(reservationService.selectByFinEtStatus(debut, fin, statutReservation.CONFIRMEE))
                .thenReturn(List.of());

        mockMvc.perform(get("/reservation/{debut}/{fin}/{s}",
                        "2026-12-10", "2026-12-15", "CONFIRMEE"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(reservationService).selectByFinEtStatus(debut, fin, statutReservation.CONFIRMEE);
    }
}
