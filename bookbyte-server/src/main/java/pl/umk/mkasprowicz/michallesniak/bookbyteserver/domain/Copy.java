package pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.Set;


@Entity
@Data
public class Copy {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Boolean canBeLoaned;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private Book book;

    @OneToMany(mappedBy = "copy")
    private Set<Loan> copyLoans;

    @OneToMany(mappedBy = "copy")
    private Set<Reservation> copyReservations;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public Boolean getCanBeLoaned() {
        return canBeLoaned;
    }

    public void setCanBeLoaned(final Boolean canBeLoaned) {
        this.canBeLoaned = canBeLoaned;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(final Book book) {
        this.book = book;
    }

    public Set<Loan> getCopyLoans() {
        return copyLoans;
    }

    public void setCopyLoans(final Set<Loan> copyLoans) {
        this.copyLoans = copyLoans;
    }

    public Set<Reservation> getCopyReservations() {
        return copyReservations;
    }

    public void setCopyReservations(final Set<Reservation> copyReservations) {
        this.copyReservations = copyReservations;
    }

}
