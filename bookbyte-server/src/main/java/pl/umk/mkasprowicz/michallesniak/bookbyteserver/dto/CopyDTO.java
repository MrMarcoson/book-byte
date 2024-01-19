package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;


public class CopyDTO {

    private Integer id;
    private Boolean canBeLoaned;
    private Integer book;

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

    public Integer getBook() {
        return book;
    }

    public void setBook(final Integer book) {
        this.book = book;
    }

}
