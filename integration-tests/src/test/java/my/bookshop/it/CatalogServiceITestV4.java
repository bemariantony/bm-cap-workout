package my.bookshop.it;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Base64;
import my.bookshop.Application;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = Application.class)
@AutoConfigureMockMvc
class CatalogServiceITestV4 {

  @Autowired private MockMvc mockMvc;

  @Test
  void testReadBooks() throws Exception {
    mockMvc
        .perform(get("/api/browse/Books").header("Authorization", basic("authenticated", "")))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.value", hasSize(greaterThanOrEqualTo(2))))
        .andExpect(jsonPath("$.value[*].title", hasItem(containsString("Wuthering Heights"))))
        .andExpect(jsonPath("$.value[*].title", hasItem(containsString("Jane Eyre"))));
  }

  private String basic(String user, String password) {
    return "Basic " + Base64.getEncoder().encodeToString((user + ":" + password).getBytes());
  }
}
