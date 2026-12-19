package mate.academy.bookingapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import mate.academy.bookingapp.model.Booking;
import mate.academy.bookingapp.model.BookingStatus;
import mate.academy.bookingapp.repository.booking.BookingRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class BookingRepositoryTest {

    private static final Long BOOKING_ID = 1L;
    private static final Long FIVE = 5L;
    private static final Long NON_EXISTING_ID = 999L;
    private static final Long ONE = 1L;
    private static final Long TEN = 10L;
    private static final Long THREE = 3L;
    private static final Long USER_ID = 1L;
    private static final Long ZERO = 0L;

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findByIdAndUserId_Existing_ReturnsBooking() {
        Optional<Booking> booking = bookingRepository.findByIdAndUserId(BOOKING_ID, USER_ID);
        assertTrue(booking.isPresent());
        assertEquals(BOOKING_ID, booking.get().getId());
    }

    @Test
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void findByIdAndUserId_NonExisting_ReturnsEmpty() {
        Optional<Booking> booking = bookingRepository.findByIdAndUserId(NON_EXISTING_ID, USER_ID);
        assertTrue(booking.isEmpty());
    }

    @Test
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void existsByAccommodationIdAndCheckInDate_Existing_ReturnsTrue() {
        Booking b = bookingRepository.findAll(Pageable.unpaged()).getContent().get(ZERO.intValue());
        boolean exists = bookingRepository
                .existsByAccommodationIdAndCheckInDateAndCheckOutDateAndUserId(
                        b.getAccommodation().getId(),
                        b.getCheckInDate(),
                        b.getCheckOutDate(),
                        b.getUser().getId()
                );
        assertTrue(exists);
    }

    @Test
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void existsByAccommodationIdAndCheckInDate_NonExistingId_ReturnsFalse() {
        boolean exists = bookingRepository
                .existsByAccommodationIdAndCheckInDateAndCheckOutDateAndUserId(
                        NON_EXISTING_ID,
                        LocalDate.now().plusDays(ONE),
                        LocalDate.now().plusDays(FIVE),
                        NON_EXISTING_ID
                );
        assertFalse(exists);
    }

    @Test
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findByUserIdAndStatus_ShouldReturnPage() {
        Page<Booking> bookings = bookingRepository
                .findByUserIdAndStatus(
                        USER_ID,
                        BookingStatus.PENDING,
                        PageRequest.of(ZERO.intValue(), TEN.intValue())
                );
        assertEquals(THREE, bookings.getTotalElements());
    }

    @Test
    @Sql(scripts = {"classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql",
            "classpath:database/accommodation/insert-one-accommodation.sql",
            "classpath:database/booking/insert-three-bookings.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {
            "classpath:database/booking/delete-all-bookings.sql",
            "classpath:database/accommodation/delete-all-accommodations.sql",
            "classpath:database/user/delete-all-users.sql"
    }, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void findExpiredBookings_ShouldReturnList() {
        List<Booking> expired = bookingRepository.findExpiredBookings(
                List.of(BookingStatus.CANCELLED, BookingStatus.PAID),
                LocalDate.now().plusDays(FIVE)
        );
        assertNotNull(expired);
    }
}

