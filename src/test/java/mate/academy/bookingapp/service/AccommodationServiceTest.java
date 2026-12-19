package mate.academy.bookingapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import mate.academy.bookingapp.dto.accommodation.AccommodationResponseDto;
import mate.academy.bookingapp.dto.accommodation.CreateAccommodationRequestDto;
import mate.academy.bookingapp.exception.EntityAlreadyExistsException;
import mate.academy.bookingapp.exception.EntityNotFoundException;
import mate.academy.bookingapp.mapper.AccommodationMapper;
import mate.academy.bookingapp.model.Accommodation;
import mate.academy.bookingapp.repository.accommodation.AccommodationRepository;
import mate.academy.bookingapp.service.accommodation.AccommodationServiceImpl;
import mate.academy.bookingapp.service.notification.event.AccommodationCreatedEvent;
import mate.academy.bookingapp.service.notification.event.AccommodationDeletedEvent;
import mate.academy.bookingapp.util.TestUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class AccommodationServiceTest {
    private static final Long ONE = 1L;
    private static final Long NON_EXISTING_ID = 999L;

    @Mock
    private AccommodationRepository accommodationRepository;
    @Mock private AccommodationMapper accommodationMapper;
    @Mock private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private AccommodationServiceImpl accommodationService;

    private final TestUtil testUtil = new TestUtil();

    @Test
    void save_ValidRequest_ShouldReturnDtoAndPublishEvent() {
        CreateAccommodationRequestDto dto = testUtil.getCreateAccommodationRequestDto();
        Accommodation accommodation = testUtil.getAccommodation();
        AccommodationResponseDto responseDto = testUtil.getSampleAccommodationResponseDto();

        when(accommodationRepository.existsByName(dto.getName())).thenReturn(false);
        when(accommodationMapper.toAccommodation(dto)).thenReturn(accommodation);
        when(accommodationMapper.toAccommodationDto(accommodation)).thenReturn(responseDto);
        when(accommodationRepository.save(accommodation)).thenReturn(accommodation);

        AccommodationResponseDto result = accommodationService.save(dto);

        assertNotNull(result);
        assertEquals(dto.getName(), result.getName());
        verify(accommodationRepository).save(accommodation);
        verify(eventPublisher).publishEvent(any(AccommodationCreatedEvent.class));
    }

    @Test
    void save_AlreadyExists_ShouldThrowEntityAlreadyExistsException() {
        CreateAccommodationRequestDto dto = testUtil.getCreateAccommodationRequestDto();
        when(accommodationRepository.existsByName(dto.getName())).thenReturn(true);

        assertThrows(EntityAlreadyExistsException.class,
                () -> accommodationService.save(dto));
    }

    @Test
    void findById_ValidId_ShouldReturnDto() {
        Accommodation accommodation = testUtil.getAccommodation();
        AccommodationResponseDto responseDto = testUtil.getSampleAccommodationResponseDto();
        when(accommodationRepository.findById(ONE)).thenReturn(Optional.of(accommodation));
        when(accommodationMapper.toAccommodationDto(accommodation)).thenReturn(responseDto);

        AccommodationResponseDto result = accommodationService.findById(ONE);

        assertNotNull(result);
        assertEquals(responseDto.getName(), result.getName());
    }

    @Test
    void findById_InvalidId_ShouldThrowEntityNotFoundException() {
        when(accommodationRepository.findById(NON_EXISTING_ID)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class,
                () -> accommodationService.findById(NON_EXISTING_ID));
    }

    @Test
    void updateById_ValidRequest_ShouldReturnDto() {
        Accommodation accommodation = testUtil.getAccommodation();
        CreateAccommodationRequestDto updateDto = testUtil.getUpdatedAccommodationRequestDto();
        AccommodationResponseDto responseDto = testUtil.getSampleAccommodationResponseDto();
        Accommodation updatedAccommodation = testUtil.getUpdatedAccommodation();

        when(accommodationRepository.findById(ONE)).thenReturn(Optional.of(accommodation));
        when(accommodationMapper.toAccommodation(any(CreateAccommodationRequestDto.class)))
                .thenReturn(updatedAccommodation);
        when(accommodationRepository.save(any(Accommodation.class)))
                .thenReturn(updatedAccommodation);
        when(accommodationMapper.toAccommodationDto(updatedAccommodation))
                .thenReturn(responseDto);
        AccommodationResponseDto result = accommodationService.updateById(ONE, updateDto);

        assertNotNull(result);
        verify(accommodationRepository).save(updatedAccommodation);
        verify(accommodationMapper).toAccommodation(updateDto);
        verify(accommodationMapper).toAccommodationDto(updatedAccommodation);
    }

    @Test
    void deleteById_ValidId_ShouldPublishEventAndDelete() {
        Accommodation accommodation = testUtil.getAccommodation();
        when(accommodationRepository.findById(ONE)).thenReturn(Optional.of(accommodation));

        accommodationService.deleteById(ONE);

        verify(accommodationRepository).deleteById(ONE);
        verify(eventPublisher).publishEvent(any(AccommodationDeletedEvent.class));
    }
}

