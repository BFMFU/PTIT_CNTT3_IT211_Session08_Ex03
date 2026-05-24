package app.product.ex03.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefundRequest {

    @NotBlank(message = "Transaction code is required")
    @Pattern(regexp = "^TXN\\d{3,}$", message = "Transaction code must follow format TXNxxx (numbers only after TXN)")
    private String transactionCode;

    @Positive(message = "Amount must be positive")
    private Double amount;
}

