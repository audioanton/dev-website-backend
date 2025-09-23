package audioanton.devwebsitebackend.controllers;

import audioanton.devwebsitebackend.dtos.ContactForm;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
@ActiveProfiles("test")
class ContactFormControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void badEmailShouldReturnProperErrorMessages() {
        try {
            var json = getContactFormAsJsonString("");
            this.mockMvc.perform(post("/contact-form")
                    .content(json)
                    .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().is4xxClientError())
                    .andExpect(content().string(containsString("error")))
                    .andExpect(content().string(containsString(ContactForm.INVALID_EMAIL_MESSAGE)))
                    .andExpect(content().string(containsString(ContactForm.EMPTY_EMAIL_MESSAGE)));
        } catch (Exception e) {
            fail("unexpected exception", e);
        }
    }

    @Test
    void unauthorizedUrlShouldReturnForbidden() {
        try {
            var json = getContactFormAsJsonString("test@email.com");

            this.mockMvc.perform(post("/contact-form")
                            .content(json)
                            .contentType(MediaType.APPLICATION_JSON)
                            .header("Origin", "https://example.com")
                            .characterEncoding("utf-8"))
                    .andExpect(status().isForbidden())
                    .andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
        } catch (Exception e) {
            fail("unexpected exception", e);
        }
    }

    @Test
    void validRequestShouldReturnSuccessMessage() {
        try {
            var json = getContactFormAsJsonString("test@example.com");
            this.mockMvc.perform(post("/contact-form")
                            .content(json)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().is2xxSuccessful())
                    .andExpect(content().string(containsString(ContactFormController.SUCCESS_MESSAGE)));
        } catch (Exception e) {
            fail("unexpected exception", e);
        }
    }

    private String getContactFormAsJsonString(String email) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsString(
                ContactForm.builder()
                        .name("test")
                        .email(email)
                        .message("test")
                        .sandboxed(true)
                        .build()
        );
    }



}