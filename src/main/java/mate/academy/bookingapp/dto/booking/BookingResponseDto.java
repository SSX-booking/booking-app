package mate.academy.bookingapp.dto.booking;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mate.academy.bookingapp.dto.address.AddressResponseDto;
import mate.academy.bookingapp.model.BookingStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDto {
    private Long bookingId;
    private String accommodationName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String accommodationType;
    private AddressResponseDto location;
    private String size;
    private BigDecimal dailyRate;
    private BookingStatus status;
    private String bookedBy;
}
