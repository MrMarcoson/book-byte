package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;


@Data
public class LoanDTO {

    private Long id;

    private LocalDate returnDate;

    private Long user;

    private Long copy;

}
