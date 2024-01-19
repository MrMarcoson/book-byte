package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TagRepository extends JpaRepository<Tag, Integer> {
}
