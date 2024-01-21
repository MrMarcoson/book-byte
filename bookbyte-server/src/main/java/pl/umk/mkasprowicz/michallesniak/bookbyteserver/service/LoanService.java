package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Loan;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.CopyRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.LoanRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final CopyRepository copyRepository;

    public LoanService(final LoanRepository loanRepository, final UserRepository userRepository,
            final CopyRepository copyRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.copyRepository = copyRepository;
    }

    public List<Loan> findAll() {
        final List<Loan> loans = loanRepository.findAll(Sort.by("id"));
        return loans.stream()
                .toList();
    }

    public Loan get(final Long id) {
        return loanRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final Loan loan) {
        //copyRepository.findById(loan.getCopy().getId()).ifPresent(loan::setCopy);
        //userRepository.findById(loan.getUser().getId()).ifPresent(loan::setUser);
        return loanRepository.save(loan).getId();
    }

    public void update(final Long id, final Loan loan) {
        final Loan loan1 = loanRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        loanRepository.save(loan);
    }

    public void delete(final Long id) {
        loanRepository.deleteById(id);
    }

}
