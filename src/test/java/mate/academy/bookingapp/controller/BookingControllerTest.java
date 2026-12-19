package mate.academy.bookingapp.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import mate.academy.bookingapp.dto.booking.BookingResponseDto;
import mate.academy.bookingapp.dto.booking.CreateBookingRequestDto;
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
public class BookingControllerTest {
    private static final String URI = "/bookings";
    private static final String URI_WITH_ID = "/bookings/{id}";
    private static final Long BOOKING_ID = 1L;
    private static final Long NON_EXISTING_ID = 9999L;

    private static MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    private final TestUtil testUtil = new TestUtil();

    @BeforeAll
    static void setUpBeforeClass(@Autowired WebApplicationContext applicationContext) {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(applicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithUserDetails(value = "john.doe@example.com",
            userDetailsServiceBeanName = "customUserDetailsService")
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void createBooking_ValidRequest_ShouldReturnCreated() throws Exception {
        CreateBookingRequestDto request = testUtil.getCreateBookingRequestDto();

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookingId").exists())
                .andExpect(jsonPath("$.accommodationName").isNotEmpty())
                .andExpect(jsonPath("$.checkInDate").value(request.getCheckInDate().toString()));
    }

    @Test
    @WithUserDetails(value = "john.doe@example.com",
            userDetailsServiceBeanName = "customUserDetailsService")
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void getBookingById_ValidId_ShouldReturnBooking() throws Exception {
        MvcResult result = mockMvc.perform(get(URI_WITH_ID, BOOKING_ID))
                .andExpect(status().isOk())
                .andReturn();

        BookingResponseDto response = objectMapper.readValue(
                result.getResponse().getContentAsString(),
                BookingResponseDto.class
        );

        assertThat(response).isNotNull();
        assertThat(response.getBookingId()).isEqualTo(BOOKING_ID);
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
    void getBookingById_NonExistingId_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(get(URI_WITH_ID, NON_EXISTING_ID))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithUserDetails(value = "john.doe@example.com",
            userDetailsServiceBeanName = "customUserDetailsService")
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void updateBooking_ValidRequest_ShouldReturnUpdated() throws Exception {
        CreateBookingRequestDto request = testUtil.getCreateBookingRequestDto();
        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(put(URI_WITH_ID, BOOKING_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookingId").value(BOOKING_ID));
    }

    @Test
    @WithUserDetails(value = "john.doe@example.com",
            userDetailsServiceBeanName = "customUserDetailsService")
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
    }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void deleteBooking_ValidId_ShouldReturnNoContent() throws Exception {
        mockMvc.perform(delete(URI_WITH_ID, BOOKING_ID))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    void getBookingsByUserIdAndStatus_ShouldReturnPage() throws Exception {
        mockMvc.perform(get(URI)
                        .param("userId", "1")
                        .param("status", "PENDING")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").exists());
    }
}
