package mate.academy.bookingapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import mate.academy.bookingapp.model.Payment;
import mate.academy.bookingapp.model.PaymentStatus;
import mate.academy.bookingapp.repository.payment.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class PaymentRepositoryTest {

    private static final Long ZERO = 0L;
    private static final Long USER_ID = 1L;
    private static final Long THREE = 3L;
    private static final Long TEN = 10L;
    private static final String NON_EXISTING_SESSION_ID = "non-existing";
    private static final String SESSION_ID = "sess_1";

    @Autowired
    private PaymentRepository paymentRepository;

    @Test
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql",
            "classpath:database/payment/insert-three-payments.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findBySessionId_Existing_ReturnsPayment() {
        Optional<Payment> payment = paymentRepository.findBySessionId(SESSION_ID);
        assertTrue(payment.isPresent());
    }

    @Test
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void findBySessionId_NonExisting_ReturnsEmpty() {
        Optional<Payment> payment = paymentRepository.findBySessionId(NON_EXISTING_SESSION_ID);
        assertTrue(payment.isEmpty());
    }

    @Test
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql",
            "classpath:database/payment/insert-three-payments.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findByBookingUserId_ShouldReturnPage() {
        Page<Payment> page = paymentRepository.findByBookingUserId(
                USER_ID,
                PageRequest.of(ZERO.intValue(), TEN.intValue())
        );
        assertEquals(THREE, page.getTotalElements());
    }

    @Test
    @Sql(scripts = {"classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql",
            "classpath:database/payment/insert-three-payments.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/payment/delete-all-payments.sql",
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findByStatus_ShouldReturnList() {
        List<Payment> list = paymentRepository.findByStatus(PaymentStatus.PENDING);
        assertFalse(list.isEmpty());
    }
}

