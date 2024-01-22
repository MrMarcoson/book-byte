package pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;


@Entity
@Data
@Table(name="_USER")
public class User {
    @Id
    private String id;

    @Column(nullable = false)
    @NotBlank(message = "{error.not_blank}")
    private String username;

    private List<String> roles;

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
