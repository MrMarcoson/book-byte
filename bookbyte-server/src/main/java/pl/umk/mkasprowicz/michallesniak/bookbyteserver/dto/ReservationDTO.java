package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;

import java.time.LocalDate;


@Data
public class ReservationDTO {

    private Long id;

    private LocalDate createdAt;

    private String status;

    private Long user;

    private Long copy;

}
