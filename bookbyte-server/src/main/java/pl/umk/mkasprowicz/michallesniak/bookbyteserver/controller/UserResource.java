package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto.UserDTO;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserResource {

    private final UserService userService;

    public UserResource(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{role}")
    public ResponseEntity<UserDTO> getUser(@PathVariable(name = "role") final String role) {
        return ResponseEntity.ok(userService.get(role));
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody @Valid final UserDTO userDTO,
            final BindingResult bindingResult) throws MethodArgumentNotValidException {
        if (!bindingResult.hasFieldErrors("role") && userDTO.getRole() == null) {
            bindingResult.rejectValue("role", "NotNull");
        }
        if (bindingResult.hasErrors()) {
            throw new MethodArgumentNotValidException(new MethodParameter(
                    this.getClass().getDeclaredMethods()[0], -1), bindingResult);
        }
        final String createdRole = userService.create(userDTO);
        return new ResponseEntity<>(createdRole, HttpStatus.CREATED);
    }

    @PutMapping("/{role}")
    public ResponseEntity<String> updateUser(@PathVariable(name = "role") final String role,
            @RequestBody @Valid final UserDTO userDTO) {
        userService.update(role, userDTO);
        return ResponseEntity.ok(role);
    }

    @DeleteMapping("/{role}")
    public ResponseEntity<Void> deleteUser(@PathVariable(name = "role") final String role) {
        userService.delete(role);
        return ResponseEntity.noContent().build();
    }

}
