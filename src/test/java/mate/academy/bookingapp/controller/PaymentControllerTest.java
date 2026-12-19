package mate.academy.bookingapp.controller;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import mate.academy.bookingapp.dto.payment.CreatePaymentRequestDto;
import mate.academy.bookingapp.exception.PaymentProcessingException;
import mate.academy.bookingapp.service.payment.PaymentProvider;
import mate.academy.bookingapp.util.TestUtil;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class PaymentControllerTest {
    private static final String URI = "/payments";
    private static final Long PAYMENT_ID = 1L;

    private static MockMvc mockMvc;
    private final TestUtil testUtil = new TestUtil();

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeAll
    static void setUpBeforeClass(@Autowired WebApplicationContext context) {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/payment/delete-all-payments.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void createPaymentSession_ValidRequest_ShouldReturnSessionUrl() throws Exception {
        CreatePaymentRequestDto request = testUtil.getCreatePaymentRequestDto();

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(post(URI)
                        .param("provider", PaymentProvider.STRIPE.name())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.sessionUrl").exists());
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/payment/delete-all-payments.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
            "classpath:database/payment/insert-one-payment.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void handleCancel_ShouldReturnMessage() throws Exception {
        mockMvc.perform(get(URI + "/cancel")
                        .param("session_id", "sess_12345"))
                .andExpect(status().isOk())
                .andExpect(content().string("Payment was cancelled. "
                        + "Payment could be done in 24 hours."));
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/payment/delete-all-payments.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
            "classpath:database/payment/insert-one-payment.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void handleSuccess_ShouldReturnMessage() throws Exception {
        mockMvc.perform(get(URI + "/success")
                        .param("session_id", "sess_12345"))
                .andExpect(status().isOk())
                .andExpect(content().string("Payment successful."));
    }

    @Test
    @WithMockUser(username = "admin@admin.com", roles = {"ADMIN"})
    void getUserPayments_ShouldReturnPage() throws Exception {
        mockMvc.perform(get(URI)
                        .param("user_id", "1")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").exists());
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
            "classpath:database/payment/insert-expired-payment.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void renewPayment_ExpiredPayment_ShouldReturnSessionUrl() throws Exception {
        mockMvc.perform(post(URI + "/{paymentId}/renew", PAYMENT_ID))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.sessionUrl").exists());
    }

    @Test
    @WithMockUser(username = "user@user.com", roles = {"USER"})
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-one-booking.sql",
            "classpath:database/payment/insert-one-payment.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void renewPayment_NonExpiredPayment_ShouldReturnError() throws Exception {
        mockMvc.perform(post(URI + "/{paymentId}/renew", PAYMENT_ID))
                .andExpect(status().isBadRequest())
                .andExpect(result -> assertInstanceOf(PaymentProcessingException.class,
                        result.getResolvedException()));
    }
}
