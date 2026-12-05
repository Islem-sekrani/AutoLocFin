package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.repositories.ContratRepository;
import tn.esprit.autolocfin.repositories.ReservationRepository;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertSame;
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
}
