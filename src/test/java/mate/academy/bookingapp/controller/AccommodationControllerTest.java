package mate.academy.bookingapp.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import mate.academy.bookingapp.dto.accommodation.AccommodationResponseDto;
import mate.academy.bookingapp.dto.accommodation.CreateAccommodationRequestDto;
import mate.academy.bookingapp.exception.EntityAlreadyExistsException;
import mate.academy.bookingapp.exception.EntityNotFoundException;
import mate.academy.bookingapp.util.TestUtil;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AccommodationControllerTest {

    protected static MockMvc mockMvc;

    private static final Long ACCOMMODATION_ID = 1L;
    private static final Long NONEXISTING_ID = 999L;
    private static final String EMPTY_NAME = "";
    private static final String URI = "/accommodations";
    private static final String URI_WITH_ID = "/accommodations/{id}";

    @Autowired
    private WebApplicationContext applicationContext;

    @Autowired
    private ObjectMapper objectMapper;

    private final TestUtil testUtil = new TestUtil();

    @BeforeAll
    static void setUp(@Autowired WebApplicationContext applicationContext) {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(applicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    @Sql(scripts = "classpath:database/accommodation/delete-all-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/accommodation/delete-all-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void saveAccommodation_ValidRequest_ShouldReturnCreatedAccommodation() throws Exception {
        CreateAccommodationRequestDto request = testUtil.getCreateAccommodationRequestDto();

        String jsonRequest = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value(request.getName()))
                .andExpect(jsonPath("$.type").value(request.getType().toString().trim()));
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    @Sql(scripts = "classpath:database/accommodation/insert-one-accommodation.sql",
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/accommodation/delete-all-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void saveAccommodation_AlreadyExists_ShouldThrowException() throws Exception {
        CreateAccommodationRequestDto request = testUtil.getCreateAccommodationRequestDto();

        String jsonRequest = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isConflict())
                .andExpect(result -> assertInstanceOf(EntityAlreadyExistsException.class,
                        result.getResolvedException()));
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = "classpath:database/accommodation/insert-three-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/accommodation/delete-all-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findAllAccommodations_ShouldReturnPageOfAccommodations() throws Exception {
        MvcResult result = mockMvc.perform(get(URI)
                        .param("page", "0")
                        .param("size", "10")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode jsonNode = objectMapper.readTree(result.getResponse().getContentAsByteArray());
        AccommodationResponseDto[] content = objectMapper.treeToValue(jsonNode.get("content"),
                AccommodationResponseDto[].class);

        assertNotNull(content);
        assertEquals(3, content.length);
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = "classpath:database/accommodation/insert-one-accommodation.sql",
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/accommodation/delete-all-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findAccommodationById_ValidId_ShouldReturnAccommodation() throws Exception {
        MvcResult result = mockMvc.perform(get(URI_WITH_ID, ACCOMMODATION_ID))
                .andExpect(status().isOk())
                .andReturn();

        AccommodationResponseDto dto = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                AccommodationResponseDto.class
        );
        assertNotNull(dto);
        assertEquals(ACCOMMODATION_ID, dto.getId());
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    public void findAccommodationById_InvalidId_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(get(URI_WITH_ID, NONEXISTING_ID))
                .andExpect(status().isNotFound())
                .andExpect(result -> assertInstanceOf(EntityNotFoundException.class,
                        result.getResolvedException()));
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    @Sql(scripts = "classpath:database/accommodation/insert-one-accommodation.sql",
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/accommodation/delete-all-accommodations.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void updateAccommodation_ValidRequest_ShouldReturnUpdatedAccommodation()
            throws Exception {
        CreateAccommodationRequestDto request = testUtil.getUpdatedAccommodationRequestDto();
        String jsonRequest = objectMapper.writeValueAsString(request);

        mockMvc.perform(put(URI_WITH_ID, ACCOMMODATION_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(request.getName()))
                .andExpect(jsonPath("$.type").value(request.getType().toString().trim()));
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    public void deleteAccommodation_ValidId_ShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete(URI_WITH_ID, ACCOMMODATION_ID))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    void updateAccommodation_NonExistingId_ShouldReturnNotFound() throws Exception {
        CreateAccommodationRequestDto request = testUtil.getUpdatedAccommodationRequestDto();
        String jsonRequest = objectMapper.writeValueAsString(request);

        mockMvc.perform(put(URI_WITH_ID, NONEXISTING_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRequest))
                .andExpect(status().isNotFound())
                .andExpect(result -> assertInstanceOf(EntityNotFoundException.class,
                        result.getResolvedException()));
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    void deleteAccommodation_NonExistingId_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(delete(URI_WITH_ID, NONEXISTING_ID))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    void saveAccommodation_InvalidRequest_ShouldReturnBadRequest() throws Exception {
        CreateAccommodationRequestDto request = testUtil.getUpdatedAccommodationRequestDto();
        request.setName(EMPTY_NAME);

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").exists());
    }
}
