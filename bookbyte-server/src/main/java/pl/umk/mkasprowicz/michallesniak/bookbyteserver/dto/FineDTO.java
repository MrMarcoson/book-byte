package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;


public class FineDTO {

    private Integer id;
    private Integer userId;
    private Integer amount;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(final Integer userId) {
        this.userId = userId;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(final Integer amount) {
        this.amount = amount;
    }

}
