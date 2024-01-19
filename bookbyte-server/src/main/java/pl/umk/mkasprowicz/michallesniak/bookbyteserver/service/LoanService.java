package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Loan;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.LoanDTO;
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

    public List<LoanDTO> findAll() {
        final List<Loan> loans = loanRepository.findAll(Sort.by("id"));
        return loans.stream()
                .map(loan -> mapToDTO(loan, new LoanDTO()))
                .toList();
    }

    public LoanDTO get(final Integer id) {
        return loanRepository.findById(id)
                .map(loan -> mapToDTO(loan, new LoanDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final LoanDTO loanDTO) {
        final Loan loan = new Loan();
        mapToEntity(loanDTO, loan);
        return loanRepository.save(loan).getId();
    }

    public void update(final Integer id, final LoanDTO loanDTO) {
        final Loan loan = loanRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(loanDTO, loan);
        loanRepository.save(loan);
    }

    public void delete(final Integer id) {
        loanRepository.deleteById(id);
    }

    private LoanDTO mapToDTO(final Loan loan, final LoanDTO loanDTO) {
        loanDTO.setId(loan.getId());
        loanDTO.setReturnDate(loan.getReturnDate());
        loanDTO.setUser(loan.getUser() == null ? null : loan.getUser().getRole());
        loanDTO.setCopy(loan.getCopy() == null ? null : loan.getCopy().getId());
        return loanDTO;
    }

    private Loan mapToEntity(final LoanDTO loanDTO, final Loan loan) {
        loan.setReturnDate(loanDTO.getReturnDate());
        final User user = loanDTO.getUser() == null ? null : userRepository.findById(loanDTO.getUser())
                .orElseThrow(() -> new NotFoundException("user not found"));
        loan.setUser(user);
        final Copy copy = loanDTO.getCopy() == null ? null : copyRepository.findById(loanDTO.getCopy())
                .orElseThrow(() -> new NotFoundException("copy not found"));
        loan.setCopy(copy);
        return loan;
    }

}
