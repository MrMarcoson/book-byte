package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import java.time.LocalDate;


public class LoanDTO {

    private Integer id;

    private LocalDate returnDate;

    @Size(max = 255)
    private String user;

    private Integer copy;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(final LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getUser() {
        return user;
    }

    public void setUser(final String user) {
        this.user = user;
    }

    public Integer getCopy() {
        return copy;
    }

    public void setCopy(final Integer copy) {
        this.copy = copy;
    }

}
