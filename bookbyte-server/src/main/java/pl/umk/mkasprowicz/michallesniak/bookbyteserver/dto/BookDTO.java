package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;


@Data
public class BookDTO {

    private Long id;

    private String title;

    private String author;

    private Integer year;

    private List<Long> tags;
}
