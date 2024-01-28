package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Loan;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.LoanService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping(value = "/api/v1/loans", produces = MediaType.APPLICATION_JSON_VALUE)
public class LoanResource {

    private final LoanService loanService;

    public LoanResource(final LoanService loanService) {
        this.loanService = loanService;
    }


    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans() {
        return ResponseEntity.ok(loanService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoan(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(loanService.get(id));
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('user')")
    public ResponseEntity<List<Loan>> getUserLoans(@AuthenticationPrincipal Jwt principal) {
        return ResponseEntity.ok(loanService.getLoansByUser(principal));
    }

    @GetMapping("/copy/{id}")
    public ResponseEntity<List<Loan>> getLoansByCopy(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(loanService.getLoansByCopy(id));
    }

    @PostMapping
    public ResponseEntity<Long> createLoan(@RequestBody @Valid final Loan loan, @AuthenticationPrincipal Jwt principal) {
        final Long createdId = loanService.create(loan, principal);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateLoan(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final Loan loan) {
        loanService.update(id, loan);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable(name = "id") final Long id) {
        loanService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
