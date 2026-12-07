package tn.esprit.autolocfin.controllers.dto;

import tn.esprit.autolocfin.Entities.statutReservation;

import java.time.LocalDate;

public record ReservationCreateRequest(
        LocalDate dateDebut,
        LocalDate dateFin,
        statutReservation statut) {
}
