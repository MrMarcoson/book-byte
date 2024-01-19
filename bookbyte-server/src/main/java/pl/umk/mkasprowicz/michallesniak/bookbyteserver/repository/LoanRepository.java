package pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Loan;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LoanRepository extends JpaRepository<Loan, Integer> {
}
