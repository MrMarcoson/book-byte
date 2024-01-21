package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import lombok.Data;

@Data
public class CopyDTO {

    private Long id;

    private Boolean canBeLoaned;

    private Long book;

}
