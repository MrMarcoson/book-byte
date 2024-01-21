package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.CopyService;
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
@RequestMapping(value = "/api/v1/copies", produces = MediaType.APPLICATION_JSON_VALUE)
public class CopyResource {

    private final CopyService copyService;

    public CopyResource(final CopyService copyService) {
        this.copyService = copyService;
    }

    @GetMapping
    public ResponseEntity<List<Copy>> getAllCopies() {
        return ResponseEntity.ok(copyService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Copy> getCopy(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(copyService.get(id));
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<List<Copy>> getCopiesByBook(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(copyService.getByBook(id));
    }

    @PostMapping
    public ResponseEntity<Long> createCopy(@RequestBody @Valid final Copy copy) {
        final Long createdId = copyService.create(copy);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateCopy(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final Copy copy) {
        copyService.update(id, copy);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCopy(@PathVariable(name = "id") final Long id) {
        copyService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
