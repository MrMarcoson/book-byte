package pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Data
@Table(name="_USER")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String role;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Loan> userLoans;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Reservation> userReservations;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Fine> userFines;
}
