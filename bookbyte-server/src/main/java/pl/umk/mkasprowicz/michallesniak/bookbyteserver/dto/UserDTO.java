package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {

    private String role;

    private Long id;
}
