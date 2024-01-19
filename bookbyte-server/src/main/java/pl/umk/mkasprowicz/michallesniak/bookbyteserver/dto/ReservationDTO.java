package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import java.time.LocalDate;


public class ReservationDTO {

    private Integer id;

    private LocalDate createdAt;

    @Size(max = 255)
    private String status;

    @Size(max = 255)
    private String user;

    private Integer copy;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(final LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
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
