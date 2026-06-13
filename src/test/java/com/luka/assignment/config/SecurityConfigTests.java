package com.luka.assignment.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class SecurityConfigTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void addMovieFormRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/movies/new"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void userRoleCannotOpenAddMovieForm() throws Exception {
        mockMvc.perform(get("/movies/new").with(httpBasic("user", "user123")))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminRoleCanOpenAddMovieForm() throws Exception {
        mockMvc.perform(get("/movies/new").with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk());
    }

    @Test
    void healthEndpointIsPublic() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/vnd.spring-boot.actuator.v3+json"));
    }

    @Test
    void languageCanChangeAtRuntime() throws Exception {
        mockMvc.perform(get("/").param("lang", "ka"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("კეთილი იყოს")));
    }
}
