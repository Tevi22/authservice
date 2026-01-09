package com.tevin.authservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tevin.authservice.model.User;
import com.tevin.authservice.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Controller-level tests for authentication endpoints.
 */
@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    private final ObjectMapper mapper = new ObjectMapper();

    @SuppressWarnings("null")
    @Test
    void loginFailure() throws Exception {
        User user = new User();
        user.setUsername("admin");
        user.setPassword("wrong");

        Mockito.when(userService.authenticate("admin", "wrong"))
                .thenReturn(false);

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(user)))
                .andExpect(status().isUnauthorized());
    }

    @SuppressWarnings("null")
    @Test
    void registerSuccess() throws Exception {
        User user = new User();
        user.setUsername("newuser");
        user.setPassword("password123");
        user.setEmail("newuser@example.com");

        Mockito.when(userService.register(Mockito.any(User.class)))
                .thenReturn(true);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(user)))
                .andExpect(status().isOk());
    }
}
