package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.CopyDTO;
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
    public ResponseEntity<List<CopyDTO>> getAllCopies() {
        return ResponseEntity.ok(copyService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CopyDTO> getCopy(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(copyService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createCopy(@RequestBody @Valid final CopyDTO copyDTO) {
        final Integer createdId = copyService.create(copyDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateCopy(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final CopyDTO copyDTO) {
        copyService.update(id, copyDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCopy(@PathVariable(name = "id") final Integer id) {
        copyService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
