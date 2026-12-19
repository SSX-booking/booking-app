package mate.academy.bookingapp.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Set;
import mate.academy.bookingapp.dto.user.UpdateUserProfileRequestDto;
import mate.academy.bookingapp.dto.user.UpdateUserRoleRequestDto;
import mate.academy.bookingapp.dto.user.UserResponseDto;
import mate.academy.bookingapp.exception.EntityNotFoundException;
import mate.academy.bookingapp.util.TestUtil;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControllerTest {
    private static final Long NON_EXISTING_ID = 999L;
    private static final Long ROLE_ID = 1L;
    private static final String URI = "/users";
    private static MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    private final TestUtil testUtil = new TestUtil();

    @BeforeAll
    static void setUpBeforeClass(@Autowired WebApplicationContext context) {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    @Sql(scripts = {"classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-all-users.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void updateUserRole_ShouldReturnUpdatedUser() throws Exception {
        UpdateUserRoleRequestDto request = new UpdateUserRoleRequestDto(Set.of("ROLE_ADMIN"));
        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(put(URI + "/{id}/role", ROLE_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    @WithUserDetails(value = "john.doe@example.com",
            userDetailsServiceBeanName = "customUserDetailsService")
    @Sql(scripts = {
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-all-users.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void updateCurrentUser_ShouldReturnUpdatedUser() throws Exception {
        UpdateUserProfileRequestDto request = new UpdateUserProfileRequestDto("John", "Doe");
        String json = objectMapper.writeValueAsString(request);

        MvcResult result = mockMvc.perform(patch(URI + "/me")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andReturn();

        UserResponseDto response = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                UserResponseDto.class
        );

        assertThat(response.getFirstName()).isEqualTo("John");
        assertThat(response.getLastName()).isEqualTo("Doe");
    }

    @Test
    @WithUserDetails(value = "john.doe@example.com",
            userDetailsServiceBeanName = "customUserDetailsService")
    @Sql(scripts = {
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql"
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-all-users.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void getCurrentUser_ShouldReturnUser() throws Exception {
        MvcResult result = mockMvc.perform(get(URI + "/me"))
                .andExpect(status().isOk())
                .andReturn();

        UserResponseDto response = objectMapper.readValue(result.getResponse().getContentAsString(),
                UserResponseDto.class);
        assertThat(response.getEmail()).isNotEmpty();
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    void updateUserRole_NonExistingId_ShouldReturnNotFound() throws Exception {
        UpdateUserRoleRequestDto request = new UpdateUserRoleRequestDto(Set.of("ROLE_ADMIN"));
        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(put(URI + "/{id}/role", NON_EXISTING_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isNotFound())
                .andExpect(result -> assertInstanceOf(EntityNotFoundException.class,
                        result.getResolvedException()));
    }
}
