package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.BookRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.CopyRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class CopyService {

    private final CopyRepository copyRepository;
    private final BookRepository bookRepository;

    public CopyService(final CopyRepository copyRepository, final BookRepository bookRepository) {
        this.copyRepository = copyRepository;
        this.bookRepository = bookRepository;
    }

    public List<Copy> findAll() {
        return copyRepository.findAll();
    }

    public Copy get(final Long id) {
        return copyRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public List<Copy> getByBook(final Long bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow(NotFoundException::new);
        return copyRepository.findAllByBook(book);
    }

    public Long create(final Copy copy) {
        bookRepository.findById(copy.getBook().getId()).ifPresent(copy::setBook);
        return copyRepository.save(copy).getId();
    }

    public void update(final Long id, final Copy copy) {
        final Copy copy1 = copyRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        copyRepository.save(copy);
    }

    public void delete(final Long id) {
        copyRepository.deleteById(id);
    }

}
