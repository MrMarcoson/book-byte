package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Fine;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.FineDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.FineRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class FineService {

    private final FineRepository fineRepository;

    public FineService(final FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    public List<FineDTO> findAll() {
        final List<Fine> fines = fineRepository.findAll(Sort.by("id"));
        return fines.stream()
                .map(fine -> mapToDTO(fine, new FineDTO()))
                .toList();
    }

    public FineDTO get(final Integer id) {
        return fineRepository.findById(id)
                .map(fine -> mapToDTO(fine, new FineDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final FineDTO fineDTO) {
        final Fine fine = new Fine();
        mapToEntity(fineDTO, fine);
        return fineRepository.save(fine).getId();
    }

    public void update(final Integer id, final FineDTO fineDTO) {
        final Fine fine = fineRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(fineDTO, fine);
        fineRepository.save(fine);
    }

    public void delete(final Integer id) {
        fineRepository.deleteById(id);
    }

    private FineDTO mapToDTO(final Fine fine, final FineDTO fineDTO) {
        fineDTO.setId(fine.getId());
        fineDTO.setUserId(fine.getUserId());
        fineDTO.setAmount(fine.getAmount());
        return fineDTO;
    }

    private Fine mapToEntity(final FineDTO fineDTO, final Fine fine) {
        fine.setUserId(fineDTO.getUserId());
        fine.setAmount(fineDTO.getAmount());
        return fine;
    }

}
