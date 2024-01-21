package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Fine;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.UserDTO;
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

    public List<UserDTO> findAll() {
        final List<User> users = userRepository.findAll(Sort.by("role"));
        return users.stream()
                .map(user -> mapToDTO(user, new UserDTO()))
                .toList();
    }

    public UserDTO get(final Long id) {
        return userRepository.findById(id)
                .map(user -> mapToDTO(user, new UserDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public String create(final UserDTO userDTO) {
        final User user = new User();
        mapToEntity(userDTO, user);
        user.setRole(userDTO.getRole());
        return userRepository.save(user).getRole();
    }

    public void update(final Long id, final UserDTO userDTO) {
        final User user = userRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(userDTO, user);
        userRepository.save(user);
    }

    public void delete(final Long id) {
        userRepository.deleteById(id);
    }

    private UserDTO mapToDTO(final User user, final UserDTO userDTO) {
        userDTO.setRole(user.getRole());
        userDTO.setId(user.getId() == null ? null : user.getId());
        return userDTO;
    }

    private User mapToEntity(final UserDTO userDTO, final User user) {
        /*
        final Fine id = userDTO.getFine() == null ? null : fineRepository.findById(userDTO.getId())
                .orElseThrow(() -> new NotFoundException("id not found"));
        user.setUserFines(id);
        user.set
         */
        return user;
    }

}
