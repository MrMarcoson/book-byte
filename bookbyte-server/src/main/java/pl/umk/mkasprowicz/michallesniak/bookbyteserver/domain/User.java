package pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;


@Entity
@Data
@Table(name="_USER")
public class User {
    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private String role;

    @OneToMany(mappedBy = "user")
    private Set<Loan> userLoans;

    @OneToMany(mappedBy = "user")
    private Set<Reservation> userReservations;

    @OneToMany(mappedBy = "user")
    private Set<Fine> userFines;

}
