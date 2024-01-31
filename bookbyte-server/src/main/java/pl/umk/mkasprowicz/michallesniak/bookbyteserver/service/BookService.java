package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
@Log4j2
public class BookService {

    private final BookRepository bookRepository;
    private final TagRepository tagRepository;

    public BookService(final BookRepository bookRepository, final TagRepository tagRepository) {
        this.bookRepository = bookRepository;
        this.tagRepository = tagRepository;
    }

    public Page<Book> findAll(int page) {
        Pageable paging = PageRequest.of(page, 10, Sort.by("title"));
        return bookRepository.findAll(paging);
    }

    public Book get(final Long id) {
        return bookRepository.findById(id)
                .orElseThrow(NotFoundException::new);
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
        book.setTags(book1.getTags());
        book.setBookCopies(book1.getBookCopies());
        bookRepository.save(book);
    }

    public void delete(final Long id) {
        bookRepository.deleteById(id);
    }

}
