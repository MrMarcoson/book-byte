package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.FineRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final FineRepository fineRepository;

    public UserService(final UserRepository userRepository, final FineRepository fineRepository) {
        this.userRepository = userRepository;
        this.fineRepository = fineRepository;
    }

    public List<User> findAll() {
        final List<User> users = userRepository.findAll(Sort.by("username"));
        return users.stream()
                .toList();
    }

    public User get(final String id) {
        return userRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public String create(final User user) {
        return userRepository.save(user).getId();
    }

    public void update(final String id, final User user) {
        final User user1 = userRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        userRepository.save(user);
    }

    public void delete(final String id) {
        userRepository.deleteById(id);
    }

}
