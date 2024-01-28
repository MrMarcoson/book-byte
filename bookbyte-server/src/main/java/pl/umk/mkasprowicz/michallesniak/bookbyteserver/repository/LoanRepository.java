package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import org.springframework.data.domain.Sort;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;

import java.util.List;


public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByCopy(Copy copy, Sort sort);
    List<Loan> findByUser(User user, Sort sort);

}
