package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Fine;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.FineService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping(value = "/api/v1/fines", produces = MediaType.APPLICATION_JSON_VALUE)
public class FineResource {

    private final FineService fineService;

    public FineResource(final FineService fineService) {
        this.fineService = fineService;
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
    public ResponseEntity<List<Fine>> getAllFines() {
        return ResponseEntity.ok(fineService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFine(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(fineService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createFine(@RequestBody @Valid final Fine fine) {
        final Long createdId = fineService.create(fine);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateFine(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final Fine fine) {
        fineService.update(id, fine);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFine(@PathVariable(name = "id") final Long id) {
        fineService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
