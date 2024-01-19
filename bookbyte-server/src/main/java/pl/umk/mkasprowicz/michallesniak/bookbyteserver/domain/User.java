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
    private String role;

    @OneToMany(mappedBy = "user")
    private Set<Loan> userLoans;

    @OneToMany(mappedBy = "user")
    private Set<Reservation> userReservations;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_id")
    private Fine id;

    public String getRole() {
        return role;
    }

    public void setRole(final String role) {
        this.role = role;
    }

    public Set<Loan> getUserLoans() {
        return userLoans;
    }

    public void setUserLoans(final Set<Loan> userLoans) {
        this.userLoans = userLoans;
    }

    public Set<Reservation> getUserReservations() {
        return userReservations;
    }

    public void setUserReservations(final Set<Reservation> userReservations) {
        this.userReservations = userReservations;
    }

    public Fine getId() {
        return id;
    }

    public void setId(final Fine id) {
        this.id = id;
    }

}
