package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.data.domain.Page;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.BookService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping(value = "/api/v1/books", produces = MediaType.APPLICATION_JSON_VALUE)
public class BookResource {

    private final BookService bookService;

    public BookResource(final BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<Page<Book>> getAllBooks(@RequestParam(defaultValue = "0") Integer page) {
        return ResponseEntity.ok(bookService.findAll(page));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(bookService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createBook(@RequestBody @Valid final Book book) {
        final Long createdId = bookService.create(book);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateBook(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final Book book) {
        bookService.update(id, book);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable(name = "id") final Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
