package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.TagService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping(value = "/api/v1/tags", produces = MediaType.APPLICATION_JSON_VALUE)
public class TagResource {

    private final TagService tagService;

    public TagResource(final TagService tagService) {
        this.tagService = tagService;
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
    public ResponseEntity<List<Tag>> getAllTags() {
        return ResponseEntity.ok(tagService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tag> getTag(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(tagService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createTag(@RequestBody @Valid final Tag tag) {
        final Long createdId = tagService.create(tag);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateTag(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final Tag tag) {
        tagService.update(id, tag);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable(name = "id") final Long id) {
        tagService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
