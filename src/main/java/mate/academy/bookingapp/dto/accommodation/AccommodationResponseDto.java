package mate.academy.bookingapp.dto.accommodation;

import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mate.academy.bookingapp.dto.address.AddressResponseDto;
import mate.academy.bookingapp.model.AccommodationType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccommodationResponseDto {
    private Long id;
    private String name;
    private AccommodationType type;
    private AddressResponseDto location;
    private String size;
    private List<String> amenities;
    private BigDecimal dailyRate;
    private Integer availability;
}
