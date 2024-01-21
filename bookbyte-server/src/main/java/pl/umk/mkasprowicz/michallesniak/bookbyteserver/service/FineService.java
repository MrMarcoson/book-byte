package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Fine;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.FineDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.FineRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;

import java.util.Collections;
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

    public List<FineDTO> findAll() {
        final List<Fine> fines = fineRepository.findAll(Sort.by("id"));
        return fines.stream()
                .map(fine -> mapToDTO(fine, new FineDTO()))
                .toList();
    }

    public FineDTO get(final Long id) {
        return fineRepository.findById(id)
                .map(fine -> mapToDTO(fine, new FineDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final FineDTO fineDTO) {
        final Fine fine = new Fine();
        mapToEntity(fineDTO, fine);
        return fineRepository.save(fine).getId();
    }

    public void update(final Long id, final FineDTO fineDTO) {
        final Fine fine = fineRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(fineDTO, fine);
        fineRepository.save(fine);
    }

    public void delete(final Long id) {
        fineRepository.deleteById(id);
    }

    private FineDTO mapToDTO(final Fine fine, final FineDTO fineDTO) {
        fineDTO.setId(fine.getId());
        fineDTO.setUser(fine.getUser().getId());
        fineDTO.setAmount(fine.getAmount());
        return fineDTO;
    }

    private Fine mapToEntity(final FineDTO fineDTO, final Fine fine) {
        fine.setId(fineDTO.getId());
        final User user = fineDTO.getUser() == null ? null : userRepository.findById(fineDTO.getUser())
                .orElseThrow(() -> new NotFoundException("user not found"));
        fine.setUser(user);
        fine.setAmount(fineDTO.getAmount());
        return fine;
    }

}
