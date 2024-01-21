package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Tag;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.BookRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.TagRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@Transactional
public class TagService {

    private final TagRepository tagRepository;
    private final BookRepository bookRepository;

    public TagService(final TagRepository tagRepository, final BookRepository bookRepository) {
        this.tagRepository = tagRepository;
        this.bookRepository = bookRepository;
    }

    public List<Tag> findAll() {
        final List<Tag> tags = tagRepository.findAll(Sort.by("id"));
        return tags.stream()
                .toList();
    }

    public Tag get(final Long id) {
        return tagRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final Tag tag) {
        return tagRepository.save(tag).getId();
    }

    public void update(final Long id, final Tag tag) {
        final Tag tag1 = tagRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        tagRepository.save(tag);
    }

    public void delete(final Long id) {
        final Tag tag = tagRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        // remove many-to-many relations at owning side
        bookRepository.findAllByTags(tag)
                .forEach(book -> book.getTags().remove(tag));
        tagRepository.delete(tag);
    }

}
