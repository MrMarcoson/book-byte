package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;

import java.util.List;


public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findAllByTags(Tag tag);

}
