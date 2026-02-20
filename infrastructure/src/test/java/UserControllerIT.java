import com.fasterxml.jackson.databind.ObjectMapper;
import com.latam.dbadapter.user.UserJpaRepository;
import com.latam.domain.user.Role;
import com.latam.infrastructure.Application;
import com.latam.infrastructure.user.UpsertUserRequest;
import com.latam.infrastructure.user.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = Application.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserControllerIT {

    @Autowired
    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private UserJpaRepository userJpaRepository;

    @BeforeEach
    public void cleanDB() {
        this.userJpaRepository.deleteAll();
    }

    @Test
    @DisplayName("Should create user successfully")
    void shouldCreateUser() throws Exception {

        UpsertUserRequest request = new UpsertUserRequest(
                "test",
                "test@test.com",
                Role.ADMIN,
                "test",
                "test",
                true
        );

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("test"))
                .andExpect(jsonPath("$.email").value("test@test.com"))
                .andExpect(jsonPath("$.role").value("ADMIN"));
    }

    @Test
    @DisplayName("Should return list of users")
    void shouldReturnUsers() throws Exception {

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    @DisplayName("Should update user successfully")
    void shouldUpdateUser() throws Exception {

        UpsertUserRequest request = new UpsertUserRequest(
                "test",
                "test@test.com",
                Role.ADMIN,
                "test",
                "test",
                true
        );

        String response = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserResponse userResponse = objectMapper.readValue(response, UserResponse.class);
        UUID id = userResponse.id();

        UpsertUserRequest updateRequest = new UpsertUserRequest(
                "test",
                "test@test.com",
                Role.ADMIN,
                "test",
                "test",
                true
        );

        mockMvc.perform(put("/api/users/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("test@test.com"))
                .andExpect(jsonPath("$.role").value("ADMIN"))
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    @DisplayName("Should delete user successfully")
    void shouldDeleteUser() throws Exception {

        UpsertUserRequest request = new UpsertUserRequest(
                "test",
                "test@test.com",
                Role.ADMIN,
                "test",
                "test",
                true
        );

        String response = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserResponse userResponse = objectMapper.readValue(response, UserResponse.class);
        UUID id = userResponse.id();

        mockMvc.perform(delete("/api/users/" + id))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Should return 404 when updating non existing user")
    void shouldReturn404WhenUserNotFound() throws Exception {

        UUID randomId = UUID.randomUUID();

        UpsertUserRequest request = new UpsertUserRequest(
                "test",
                "test@test.com",
                Role.ADMIN,
                "test",
                "test",
                true
        );

        mockMvc.perform(put("/api/users/" + randomId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().is4xxClientError());

        mockMvc.perform(delete("/api/users/" + randomId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().is4xxClientError());
    }
}
