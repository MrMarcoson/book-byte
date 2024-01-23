package pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Entity
@Data
public class Copy {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Boolean accessible;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id")
    private Book book;

    @JsonIgnore
    @OneToMany(mappedBy = "copy", cascade = CascadeType.ALL)
    private List<Loan> copyLoans = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "copy", cascade = CascadeType.ALL)
    private List<Reservation> copyReservations = new ArrayList<>();

}
