package mate.academy.bookingapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import mate.academy.bookingapp.dto.payment.PaymentResponseDto;
import mate.academy.bookingapp.exception.EntityNotFoundException;
import mate.academy.bookingapp.mapper.PaymentMapper;
import mate.academy.bookingapp.model.Booking;
import mate.academy.bookingapp.model.BookingStatus;
import mate.academy.bookingapp.model.Payment;
import mate.academy.bookingapp.model.PaymentStatus;
import mate.academy.bookingapp.repository.booking.BookingRepository;
import mate.academy.bookingapp.repository.payment.PaymentRepository;
import mate.academy.bookingapp.service.payment.PaymentFactory;
import mate.academy.bookingapp.service.payment.PaymentProvider;
import mate.academy.bookingapp.service.payment.PaymentServiceImpl;
import mate.academy.bookingapp.service.payment.PaymentStrategy;
import mate.academy.bookingapp.util.TestUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    private static final Long ONE = 1L;
    private static final Long ZERO = 0L;
    private static final Long TEN = 10L;
    private static final Long PAYMENT_ID = 1L;
    private static final Long BOOKING_ID = 1L;
    private static final Long USER_ID = 1L;
    private static final String SESSION_ID = "session_123";
    private static final Long NON_EXISTING_ID = 999L;

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private PaymentMapper paymentMapper;

    @Mock
    private PaymentFactory paymentFactory;

    @Mock
    private PaymentStrategy paymentStrategy;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private final TestUtil testUtil = new TestUtil();

    @Test
    void getAllPayments_ShouldReturnPageOfPayments() {
        Pageable pageable = PageRequest.of(ZERO.intValue(), TEN.intValue());
        Payment payment = new Payment();
        payment.setId(PAYMENT_ID);

        Page<Payment> page = new PageImpl<>(List.of(payment));

        when(paymentRepository.findByBookingUserId(USER_ID, pageable)).thenReturn(page);
        when(paymentMapper.toPaymentResponseDto(payment))
                .thenReturn(testUtil.getSamplePaymentResponseDto());

        Page<PaymentResponseDto> result = paymentService.getAllPayments(USER_ID, pageable);

        assertNotNull(result);
        assertEquals(ONE, result.getTotalElements());
        verify(paymentRepository).findByBookingUserId(USER_ID, pageable);
    }

    @Test
    void createPayment_ShouldReturnSessionUrl() {
        when(paymentFactory.getStrategy(PaymentProvider.STRIPE)).thenReturn(paymentStrategy);
        when(paymentStrategy.createPaymentSession(BOOKING_ID))
                .thenReturn("https://session.url/12345");

        String sessionUrl = paymentService.createPayment(
                BOOKING_ID,
                USER_ID,
                PaymentProvider.STRIPE
        );
        assertNotNull(sessionUrl);
        assertEquals("https://session.url/12345", sessionUrl);
        verify(paymentStrategy).createPaymentSession(BOOKING_ID);
    }

    @Test
    void handlePaymentSuccess_ShouldUpdatePaymentAndBookingStatus() {
        Booking booking = new Booking();
        booking.setId(BOOKING_ID);
        Payment payment = new Payment();
        payment.setId(PAYMENT_ID);
        payment.setBooking(booking);

        when(paymentRepository.findBySessionId(SESSION_ID)).thenReturn(Optional.of(payment));
        when(bookingRepository.findById(BOOKING_ID)).thenReturn(Optional.of(booking));
        when(bookingRepository.save(booking)).thenReturn(booking);
        when(paymentRepository.save(payment)).thenReturn(payment);

        paymentService.handlePaymentSuccess(SESSION_ID);

        assertEquals(PaymentStatus.COMPLETED, payment.getStatus());
        assertEquals(BookingStatus.PAID, booking.getStatus());
        verify(paymentRepository).save(payment);
        verify(bookingRepository).save(booking);
    }

    @Test
    void handlePaymentSuccess_InvalidSessionId_ShouldThrowException() {
        when(paymentRepository.findBySessionId(SESSION_ID)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> paymentService.handlePaymentSuccess(SESSION_ID));
    }

    @Test
    void handlePaymentCancel_InvalidSessionId_ShouldThrowException() {
        when(paymentRepository.findBySessionId(SESSION_ID)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> paymentService.handlePaymentCancel(SESSION_ID));
    }

    @Test
    void findById_ValidId_ShouldReturnPayment() {
        Payment payment = new Payment();
        payment.setId(PAYMENT_ID);

        when(paymentRepository.findById(PAYMENT_ID)).thenReturn(Optional.of(payment));

        Payment result = paymentService.findById(PAYMENT_ID);

        assertNotNull(result);
        assertEquals(PAYMENT_ID, result.getId());
    }

    @Test
    void findById_InvalidId_ShouldThrowException() {
        when(paymentRepository.findById(NON_EXISTING_ID)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> paymentService.findById(NON_EXISTING_ID));
    }
}
