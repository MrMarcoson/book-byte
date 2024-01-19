package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.CopyDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.BookRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.CopyRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class CopyService {

    private final CopyRepository copyRepository;
    private final BookRepository bookRepository;

    public CopyService(final CopyRepository copyRepository, final BookRepository bookRepository) {
        this.copyRepository = copyRepository;
        this.bookRepository = bookRepository;
    }

    public List<CopyDTO> findAll() {
        final List<Copy> copies = copyRepository.findAll(Sort.by("id"));
        return copies.stream()
                .map(copy -> mapToDTO(copy, new CopyDTO()))
                .toList();
    }

    public CopyDTO get(final Integer id) {
        return copyRepository.findById(id)
                .map(copy -> mapToDTO(copy, new CopyDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final CopyDTO copyDTO) {
        final Copy copy = new Copy();
        mapToEntity(copyDTO, copy);
        return copyRepository.save(copy).getId();
    }

    public void update(final Integer id, final CopyDTO copyDTO) {
        final Copy copy = copyRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(copyDTO, copy);
        copyRepository.save(copy);
    }

    public void delete(final Integer id) {
        copyRepository.deleteById(id);
    }

    private CopyDTO mapToDTO(final Copy copy, final CopyDTO copyDTO) {
        copyDTO.setId(copy.getId());
        copyDTO.setCanBeLoaned(copy.getCanBeLoaned());
        copyDTO.setBook(copy.getBook() == null ? null : copy.getBook().getId());
        return copyDTO;
    }

    private Copy mapToEntity(final CopyDTO copyDTO, final Copy copy) {
        copy.setCanBeLoaned(copyDTO.getCanBeLoaned());
        final Book book = copyDTO.getBook() == null ? null : bookRepository.findById(copyDTO.getBook())
                .orElseThrow(() -> new NotFoundException("book not found"));
        copy.setBook(book);
        return copy;
    }

}
