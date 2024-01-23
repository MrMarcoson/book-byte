package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CopyRepository extends JpaRepository<Copy, Long> {
    List<Copy> findByBook(Book book);

    @Query("SELECT c FROM Copy c WHERE c.accessible = :accessible AND c.book = :book")
    List<Copy> findAccessibleCopies(@Param("accessible") Boolean accessible, @Param("book") Book book);

}
