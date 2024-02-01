package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import org.springframework.security.oauth2.jwt.Jwt;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Loan;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.CopyRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.LoanRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final CopyRepository copyRepository;

    private final CopyService copyService;

    public LoanService(final LoanRepository loanRepository, final UserRepository userRepository,
                       final CopyRepository copyRepository, final CopyService copyService) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.copyRepository = copyRepository;
        this.copyService = copyService;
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

    public List<Loan> getLoansByCopy(final Long id) {
        Copy copy = copyRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        return loanRepository.findByCopy(copy, Sort.by(Sort.Direction.ASC, "returnDate"));
    }

    public List<Loan> getLoansByUser(final Jwt principal) {
        User user = userRepository.findById(principal.getClaims().get("sub").toString())
                .orElseThrow(NotFoundException::new);
        return loanRepository.findByUser(user, Sort.by(Sort.Direction.ASC, "returnDate"));
    }

    public Long create(final Loan loan, final Jwt principal) {
        loan.setReturnDate(LocalDate.now().plusWeeks(2));
        User user = userRepository.findById(principal.getClaims().get("sub").toString())
                .orElseThrow(NotFoundException::new);
        loan.setUser(user);
        copyService.changeAccessible(loan.getCopy().getId(), false);
        return loanRepository.save(loan).getId();
    }

    public void update(final Long id, final Loan loan) {
        final Loan loan1 = loanRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        loanRepository.save(loan);
    }

    public void delete(final Long id) {
        Loan loan = get(id);
        copyService.changeAccessible(loan.getCopy().getId(), true);
        loanRepository.deleteById(id);
    }

}
