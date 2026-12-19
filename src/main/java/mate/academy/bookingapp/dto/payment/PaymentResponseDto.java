package mate.academy.bookingapp.dto.payment;

import java.math.BigDecimal;
import java.net.URL;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mate.academy.bookingapp.model.PaymentStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDto {
    private Long id;
    private PaymentStatus status;
    private Long bookingId;
    private URL sessionUrl;
    private String sessionId;
    private BigDecimal amountToPay;
}
