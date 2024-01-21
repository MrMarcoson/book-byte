package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.LoanDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.LoanService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/v1/loans", produces = MediaType.APPLICATION_JSON_VALUE)
public class LoanResource {

    private final LoanService loanService;

    public LoanResource(final LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public ResponseEntity<List<LoanDTO>> getAllLoans() {
        return ResponseEntity.ok(loanService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanDTO> getLoan(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(loanService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createLoan(@RequestBody @Valid final LoanDTO loanDTO) {
        final Long createdId = loanService.create(loanDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateLoan(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final LoanDTO loanDTO) {
        loanService.update(id, loanDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable(name = "id") final Long id) {
        loanService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
