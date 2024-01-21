package pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Data
public class Fine {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer amount;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

}
