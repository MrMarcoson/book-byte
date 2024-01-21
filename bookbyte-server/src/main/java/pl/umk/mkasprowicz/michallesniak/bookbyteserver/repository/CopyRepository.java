package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CopyRepository extends JpaRepository<Copy, Long> {
    List<Copy> findAllByBook(Book book);
}
