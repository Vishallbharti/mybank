package com.mybank.accountservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferRequest {
    @NotBlank
    private String sourceAccount;

    @NotBlank
    private String targetAccount;

    @DecimalMin(value = "1.0", message = "Transfer amount must be greater than 0")
    private BigDecimal amount;
}
