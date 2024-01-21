package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import lombok.extern.log4j.Log4j2;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.BookDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.BookRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.TagRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import jakarta.transaction.Transactional;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@Transactional
@Log4j2
public class BookService {

    private final BookRepository bookRepository;
    private final TagRepository tagRepository;

    public BookService(final BookRepository bookRepository, final TagRepository tagRepository) {
        this.bookRepository = bookRepository;
        this.tagRepository = tagRepository;
    }

    public List<BookDTO> findAll() {
        final List<Book> books = bookRepository.findAll(Sort.by("id"));
        return books.stream()
                .map(book -> mapToDTO(book, new BookDTO()))
                .toList();
    }

    public BookDTO get(final Long id) {
        return bookRepository.findById(id)
                .map(book -> mapToDTO(book, new BookDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final BookDTO bookDTO) {
        final Book book = new Book();
        log.info(bookDTO);
        mapToEntity(bookDTO, book);
        log.info(book);
        return bookRepository.save(book).getId();
    }

    public void update(final Long id, final BookDTO bookDTO) {
        final Book book = bookRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(bookDTO, book);
        bookRepository.save(book);
    }

    public void delete(final Long id) {
        bookRepository.deleteById(id);
    }

    private BookDTO mapToDTO(final Book book, final BookDTO bookDTO) {
        bookDTO.setId(book.getId());
        bookDTO.setTitle(book.getTitle());
        bookDTO.setAuthor(book.getAuthor());
        bookDTO.setYear(book.getPublishedYear());
        bookDTO.setTags(book.getTags().stream()
                .map(tag -> tag.getId())
                .toList());
        return bookDTO;
    }

    private Book mapToEntity(final BookDTO bookDTO, final Book book) {
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setPublishedYear(bookDTO.getYear());
        final List<Tag> tags = tagRepository.findAllById(
                bookDTO.getTags() == null ? Collections.emptyList() : bookDTO.getTags());
        if (tags.size() != (bookDTO.getTags() == null ? 0 : bookDTO.getTags().size())) {
            throw new NotFoundException("one of tags not found");
        }
        book.setTags(tags.stream().collect(Collectors.toSet()));
        return book;
    }

}
