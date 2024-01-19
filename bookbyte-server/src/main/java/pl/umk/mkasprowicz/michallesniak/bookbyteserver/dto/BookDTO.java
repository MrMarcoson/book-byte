package pl.umk.mkasprowicz.michallesniak.bookbyteserver.dto;

import jakarta.validation.constraints.Size;
import java.util.List;


public class BookDTO {

    private Integer id;

    @Size(max = 255)
    private String title;

    @Size(max = 255)
    private String author;

    private Integer year;

    private List<Integer> tags;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(final String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(final String author) {
        this.author = author;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(final Integer year) {
        this.year = year;
    }

    public List<Integer> getTags() {
        return tags;
    }

    public void setTags(final List<Integer> tags) {
        this.tags = tags;
    }

}
