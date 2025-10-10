package login_producer.controller;


import login_producer.model.SessionEvent;
import login_producer.service.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.anonymous;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class LoginControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private KafkaProducerService kafkaProducerService;

    @Test
    @WithMockUser(username = "admin", password = "password")
    void testSuccessfulLogin() throws Exception {
        String requestBody = "{\"userId\": \"user1\"}";

        mockMvc.perform(post("/login")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(content().string("Login successful, event sent"));

        verify(kafkaProducerService).sendSessionEvent(any(SessionEvent.class));
    }

    @Test
    @WithMockUser(username = "admin", password = "password")
    void testInvalidLoginMissingUserId() throws Exception {
        String requestBody = "{}";

        mockMvc.perform(MockMvcRequestBuilders.post("/login")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("User ID is required"));
    }

    @Test
    void testUnauthorizedAccess() throws Exception {
        String requestBody = "{\"userId\": \"user1\"}";

        mockMvc.perform(post("/login")
                        .with(anonymous()) // Simula una petición sin autenticación
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(requestBody))
                .andExpect(status().isUnauthorized()); // Espera un 401
    }



}
