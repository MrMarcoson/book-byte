package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.ReservationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping(value = "/api/v1/reservations", produces = MediaType.APPLICATION_JSON_VALUE)
public class ReservationResource {

    private final ReservationService reservationService;

    public ReservationResource(final ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservation(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(reservationService.get(id));
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('user')")
    public ResponseEntity<List<Reservation>> getUserReservations(@AuthenticationPrincipal Jwt principal) {
        return ResponseEntity.ok(reservationService.getReservationsByUser(principal));
    }

    @GetMapping("/copy/{id}")
    public ResponseEntity<List<Reservation>> getReservationsByCopy(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(reservationService.getReservationsByCopy(id));
    }

    @PostMapping
    public ResponseEntity<Long> createReservation(
            @AuthenticationPrincipal Jwt principal,
            @RequestBody @Valid final Reservation reservation) {
        final Long createdId = reservationService.create(reservation, principal);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateReservation(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final Reservation reservation) {
        reservationService.update(id, reservation);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable(name = "id") final Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
