package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleException(MethodArgumentNotValidException ex) {
        BindingResult result = ex.getBindingResult();
        String errorMsg = "";

        if(result.hasErrors()) {
            for (FieldError error : result.getFieldErrors()) {
                String fieldName = error.getField();
                String errorMessage = error.getDefaultMessage();

                errorMsg += "Field: " + fieldName + ", Error: " + errorMessage + "\n";
            }
        }
        return new ResponseEntity<>(errorMsg, ex.getHeaders(), HttpStatus.BAD_REQUEST);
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

    @PostMapping
    public ResponseEntity<Long> createReservation(
            @RequestBody @Valid final Reservation reservation) {
        final Long createdId = reservationService.create(reservation);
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
