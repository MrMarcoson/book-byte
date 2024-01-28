package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import org.springframework.data.domain.Sort;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;

import java.util.List;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCopy(Copy copy, Sort sort);
    List<Reservation> findByUser(User user, Sort sort);
}
