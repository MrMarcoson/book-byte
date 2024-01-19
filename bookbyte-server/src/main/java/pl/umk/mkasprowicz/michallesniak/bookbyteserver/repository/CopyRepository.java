package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CopyRepository extends JpaRepository<Copy, Integer> {
}
