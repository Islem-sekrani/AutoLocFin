package tn.esprit.autolocfin.controllers.dto;

import tn.esprit.autolocfin.Entities.statutReservation;

import java.time.LocalDate;

public record ReservationUpdateRequest(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        statutReservation statut) {
}
