package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.FineDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.FineService;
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
@RequestMapping(value = "/api/v1/fines", produces = MediaType.APPLICATION_JSON_VALUE)
public class FineResource {

    private final FineService fineService;

    public FineResource(final FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping
    public ResponseEntity<List<FineDTO>> getAllFines() {
        return ResponseEntity.ok(fineService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FineDTO> getFine(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(fineService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createFine(@RequestBody @Valid final FineDTO fineDTO) {
        final Integer createdId = fineService.create(fineDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateFine(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final FineDTO fineDTO) {
        fineService.update(id, fineDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFine(@PathVariable(name = "id") final Integer id) {
        fineService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
