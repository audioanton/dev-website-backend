package audioanton.devwebsitebackend.controllers;

import audioanton.devwebsitebackend.dtos.ContactForm;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MailControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void malformedContactFormShouldReturnErrorMessages() {
        ContactForm invalidEmail = ContactForm.builder().name("test").message("message").email("").build();
        ContactForm invalidName = ContactForm.builder().name("").message("message").email("test@example.com").build();
        var invalidMailResponse = this.restTemplate.postForObject("http://localhost:" + port + "/mail", invalidEmail, String.class);
        assertTrue(invalidMailResponse.contains("error"));
        assertTrue(invalidMailResponse.contains(ContactForm.EMPTY_EMAIL_MESSAGE));
        assertTrue(invalidMailResponse.contains(ContactForm.INVALID_EMAIL_MESSAGE));

        var invalidNameResponse = this.restTemplate.postForObject("http://localhost:" + port + "/mail", invalidName, String.class);
        assertTrue(invalidNameResponse.contains("error"));
        assertTrue(invalidNameResponse.contains(ContactForm.EMPTY_NAME_MESSAGE));
    }

    @Test
    void unauthorizedUrlShouldReturnForbidden() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            var json = mapper.writeValueAsString(
                    ContactForm.builder()
                            .name("test")
                            .email("test@example.com")
                            .message("test")
                            .build()
            );

            this.mockMvc.perform(post("/mail")
                            .content(json)
                            .contentType(MediaType.APPLICATION_JSON)
                            .header("Origin", "https://example.com")
                            .characterEncoding("utf-8"))
                    .andDo(print())
                    .andExpect(status().isForbidden())
                    .andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
        } catch (Exception e) {
            fail("unexpected exception", e);
        }
    }

}