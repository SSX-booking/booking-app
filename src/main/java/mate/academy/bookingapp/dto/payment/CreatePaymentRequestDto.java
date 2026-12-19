package mate.academy.bookingapp.dto.payment;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreatePaymentRequestDto {
    @NotNull(message = "Booking id cannot be null")
    private Long bookingId;
    @NotNull(message = "User id cannot be null")
    private Long userId;
}
