package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, String> {
}
