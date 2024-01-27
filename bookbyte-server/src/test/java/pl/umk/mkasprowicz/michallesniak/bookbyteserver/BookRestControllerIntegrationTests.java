package pl.umk.mkasprowicz.michallesniak.bookbyteserver;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Book;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.service.BookService;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.assertj.core.api.Assertions.assertThat;

@RunWith(SpringRunner.class)
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.MOCK,
        classes = BookbyteServerApplication.class)
@AutoConfigureMockMvc
public class BookRestControllerIntegrationTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BookService bookService;

    @Test
    public void givenEmployees_whenGetEmployees_thenStatus200() throws Exception {
        Book book = new Book();
        book.setId(1L);
        book.setAuthor("Author1");
        book.setTitle("Title1");

        bookService.create(book);

        MvcResult mvcResult = mvc.perform(get("/api/v1/books")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        Book[] results = objectMapper.readValue(mvcResult.getResponse().getContentAsString(), Book[].class);
        assertThat(results.length).isEqualTo(1);

        Book result = results[0];

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(book.getId());
        assertThat(result.getTitle()).isEqualTo(book.getTitle());
        assertThat(result.getAuthor()).isEqualTo(book.getAuthor());
    }
}
