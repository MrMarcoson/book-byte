package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Fine;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FineRepository extends JpaRepository<Fine, Integer> {
}
