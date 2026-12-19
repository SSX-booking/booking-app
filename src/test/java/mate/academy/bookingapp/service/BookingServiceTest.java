package mate.academy.bookingapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import mate.academy.bookingapp.dto.booking.BookingResponseDto;
import mate.academy.bookingapp.dto.booking.CreateBookingRequestDto;
import mate.academy.bookingapp.exception.BookingCreationException;
import mate.academy.bookingapp.exception.EntityNotFoundException;
import mate.academy.bookingapp.mapper.BookingMapper;
import mate.academy.bookingapp.model.Accommodation;
import mate.academy.bookingapp.model.Booking;
import mate.academy.bookingapp.model.BookingStatus;
import mate.academy.bookingapp.model.User;
import mate.academy.bookingapp.repository.accommodation.AccommodationRepository;
import mate.academy.bookingapp.repository.booking.BookingRepository;
import mate.academy.bookingapp.repository.user.UserRepository;
import mate.academy.bookingapp.service.booking.BookingServiceImpl;
import mate.academy.bookingapp.service.notification.event.BookingCancelledEvent;
import mate.academy.bookingapp.service.notification.event.BookingCreatedEvent;
import mate.academy.bookingapp.util.TestUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {
    private static final Long ONE = 1L;
    private static final Long NON_EXISTING_ID = 999L;

    @Mock private BookingRepository bookingRepository;
    @Mock
    private AccommodationRepository accommodationRepository;
    @Mock private BookingMapper bookingMapper;
    @Mock private UserRepository userRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private BookingServiceImpl bookingService;

    private final TestUtil testUtil = new TestUtil();

    @Test
    void save_ValidBooking_ShouldReturnDtoAndPublishEvent() {
        CreateBookingRequestDto dto = testUtil.getCreateBookingRequestDto();
        User user = testUtil.getUser();
        Accommodation accommodation = testUtil.getAccommodation();
        Booking booking = testUtil.getBooking();
        BookingResponseDto responseDto = testUtil.getBookingResponseDto();

        when(bookingRepository.existsByUserIdAndStatus(ONE, BookingStatus.PENDING))
                .thenReturn(false);
        when(accommodationRepository.findById(dto.getAccommodationId()))
                .thenReturn(Optional.of(accommodation));
        when(bookingRepository.existsByAccommodationIdAndCheckInDateAndCheckOutDateAndUserId(
                accommodation.getId(), dto.getCheckInDate(), dto.getCheckOutDate(), ONE))
                .thenReturn(false);
        when(userRepository.findById(ONE)).thenReturn(Optional.of(user));
        when(bookingMapper.toBooking(dto)).thenReturn(booking);
        when(bookingMapper.toBookingResponseDto(booking)).thenReturn(responseDto);
        when(bookingRepository.save(booking)).thenReturn(booking);
        when(accommodationRepository.save(accommodation)).thenReturn(accommodation);

        BookingResponseDto result = bookingService.save(dto, ONE);

        assertNotNull(result);
        verify(eventPublisher).publishEvent(any(BookingCreatedEvent.class));
        assertEquals(responseDto.getBookingId(), result.getBookingId());
    }

    @Test
    void save_DuplicatePendingBooking_ShouldThrowBookingCreationException() {
        CreateBookingRequestDto dto = testUtil.getCreateBookingRequestDto();
        when(bookingRepository.existsByUserIdAndStatus(ONE, BookingStatus.PENDING))
                .thenReturn(true);
        assertThrows(BookingCreationException.class, () -> bookingService.save(dto, ONE));
    }

    @Test
    void findById_Valid_ShouldReturnDto() {
        Booking booking = testUtil.getBooking();
        BookingResponseDto responseDto = testUtil.getBookingResponseDto();
        when(bookingRepository.findByIdAndUserId(ONE, ONE)).thenReturn(Optional.of(booking));
        when(bookingMapper.toBookingResponseDto(booking)).thenReturn(responseDto);

        BookingResponseDto result = bookingService.findById(ONE, ONE);
        assertEquals(responseDto.getBookingId(), result.getBookingId());
    }

    @Test
    void findById_Invalid_ShouldThrowEntityNotFoundException() {
        when(bookingRepository.findByIdAndUserId(NON_EXISTING_ID, ONE))
                .thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class,
                () -> bookingService.findById(NON_EXISTING_ID, ONE));
    }

    @Test
    void deleteBooking_ValidBooking_ShouldPublishEvent() {
        Booking booking = testUtil.getBooking();
        Accommodation accommodation = testUtil.getAccommodation();
        booking.setAccommodation(accommodation);
        when(bookingRepository.findByIdAndUserId(ONE, ONE))
                .thenReturn(Optional.of(booking));

        bookingService.deleteBooking(ONE, ONE);

        verify(bookingRepository).save(booking);
        verify(bookingRepository).deleteById(ONE);
        verify(accommodationRepository).save(accommodation);
        verify(eventPublisher).publishEvent(any(BookingCancelledEvent.class));
    }
}

