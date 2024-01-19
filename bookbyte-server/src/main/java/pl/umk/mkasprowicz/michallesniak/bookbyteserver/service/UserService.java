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

    public UserDTO get(final String role) {
        return userRepository.findById(role)
                .map(user -> mapToDTO(user, new UserDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public String create(final UserDTO userDTO) {
        final User user = new User();
        mapToEntity(userDTO, user);
        user.setRole(userDTO.getRole());
        return userRepository.save(user).getRole();
    }

    public void update(final String role, final UserDTO userDTO) {
        final User user = userRepository.findById(role)
                .orElseThrow(NotFoundException::new);
        mapToEntity(userDTO, user);
        userRepository.save(user);
    }

    public void delete(final String role) {
        userRepository.deleteById(role);
    }

    private UserDTO mapToDTO(final User user, final UserDTO userDTO) {
        userDTO.setRole(user.getRole());
        userDTO.setId(user.getId() == null ? null : user.getId().getId());
        return userDTO;
    }

    private User mapToEntity(final UserDTO userDTO, final User user) {
        final Fine id = userDTO.getId() == null ? null : fineRepository.findById(userDTO.getId())
                .orElseThrow(() -> new NotFoundException("id not found"));
        user.setId(id);
        return user;
    }

}
