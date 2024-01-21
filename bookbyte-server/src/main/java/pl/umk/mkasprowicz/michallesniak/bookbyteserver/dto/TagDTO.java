package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class TagDTO {

    private Long id;

    private String name;

}
