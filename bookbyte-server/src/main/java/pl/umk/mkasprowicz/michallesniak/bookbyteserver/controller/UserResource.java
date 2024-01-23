package pl.umk.mkasprowicz.michallesniak.bookbyteserver.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.UserService;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;


@RestController
@RequestMapping(value = "/api/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasRole('user')")
public class UserResource {

    private final UserService userService;

    public UserResource(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/data")
    @PreAuthorize("hasRole('admin')")
    public HashMap  getUserData(@AuthenticationPrincipal Jwt principal) {
        return new HashMap(){{
            put("1", principal.getClaims());
            put("2", principal.getHeaders());
            put("3", principal.getAudience());
            put("3", principal.getIssuer());
        }};
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable(name = "id") final String id) {
        return ResponseEntity.ok(userService.get(id));
    }

    @PostMapping
    public ResponseEntity<String> createUser(@AuthenticationPrincipal Jwt principal) {
        User user = new User();
        user.setId(principal.getClaims().get("sub").toString());
        user.setUsername(principal.getClaims().get("preferred_username").toString());
        String createdId = userService.create(user);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable(name = "id") final String id,
                                           @RequestBody @Valid final User user) {
        userService.update(id, user);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable(name = "role") final String id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
