package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Fine;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.FineRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class FineService {

    private final FineRepository fineRepository;
    private final UserRepository userRepository;

    public FineService(final FineRepository fineRepository, UserRepository userRepository) {
        this.fineRepository = fineRepository;
        this.userRepository = userRepository;
    }

    public List<Fine> findAll() {
        return fineRepository.findAll(Sort.by("id"));
    }

    public Fine get(final Long id) {
        return fineRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final Fine fine) {
        userRepository.findById(fine.getUser().getId()).ifPresent(fine::setUser);
        return fineRepository.save(fine).getId();
    }

    public void update(final Long id, final Fine fine) {
        final Fine fine1 = fineRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        fineRepository.save(fine);
    }

    public void delete(final Long id) {
        fineRepository.deleteById(id);
    }

}
