package tn.esprit.autolocfin.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.Service.IResevationService;
import tn.esprit.autolocfin.controllers.dto.ReservationCreateRequest;
import tn.esprit.autolocfin.controllers.dto.ReservationUpdateRequest;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final IResevationService ires;

    @PostMapping("/addRes")
    Reservation ajouterReservation(@RequestBody ReservationCreateRequest request){
        Reservation reservation = new Reservation(
                null,
                request.dateDebut(),
                request.dateFin(),
                request.statut());
        return ires.ajouterReservation(reservation);
    }
    @DeleteMapping("/DeleteRes/{idReservation}")
        void supprimerReservation(@PathVariable Long idReservation){
        ires.supprimerReservation(idReservation);
    }
    @PutMapping("/UpdateRes")
    public Reservation modifierReservation(@RequestBody ReservationUpdateRequest request) {
        Reservation reservation = new Reservation(
                request.idReservation(),
                request.dateDebut(),
                request.dateFin(),
                request.statut());
        return ires.modifierReservation(reservation);
    }

    @PostMapping("/addListRes")
    public List<Reservation> ajouterListe(@RequestBody List<ReservationCreateRequest> requests) {
        List<Reservation> reservations = requests.stream()
                .map(request -> new Reservation(
                        null,
                        request.dateDebut(),
                        request.dateFin(),
                        request.statut()))
                .toList();
        return ires.ajouterListe(reservations);
    }

    @GetMapping("/getAllRes")
    public List<Reservation> afficherListe() {
        return ires.afficherListe();
    }
    @GetMapping("/getRes/{idReservation}")
    public Reservation reservationparId(@PathVariable Long idReservation) {
        return ires.reservationparId(idReservation);
    }
    @GetMapping("/searchByDate/{date}")
    Reservation selectRByDB (@PathVariable LocalDate date){
        return ires.selectRByDB(date);
    }
    @GetMapping("/{debut}/{fin}/{s}")
    List<Reservation> selectByFinEtStatus(@PathVariable("debut") LocalDate debut,
                                          @PathVariable("fin") LocalDate fin,
                                          @PathVariable("s") statutReservation s){
        return ires.selectByFinEtStatus(debut, fin, s);
    }
}
