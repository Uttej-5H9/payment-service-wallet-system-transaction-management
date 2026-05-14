package payment_service.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponseDTO {

    private String message;
    private String transactionReference;
    private Double remainingBalance;
    private String status;
}
