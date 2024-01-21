package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import lombok.extern.log4j.Log4j2;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.BookRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.TagRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import jakarta.transaction.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final TagRepository tagRepository;

    public BookService(final BookRepository bookRepository, final TagRepository tagRepository) {
        this.bookRepository = bookRepository;
        this.tagRepository = tagRepository;
    }

    public List<Book> findAll() {
        List<Book> books = bookRepository.findAll();
        return books;
    }

    public Book get(final Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        return book;
    }

    public Long create(final Book book) {
        List<Tag> tags = new ArrayList<>();
        book.getTags().forEach(tag -> tagRepository.findById(tag.getId()).ifPresent(tags::add));
        book.setTags(tags);
        return bookRepository.save(book).getId();
    }

    public void update(final Long id, final Book book) {
        final Book book1 = bookRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        bookRepository.save(book);
    }

    public void delete(final Long id) {
        bookRepository.deleteById(id);
    }

}
