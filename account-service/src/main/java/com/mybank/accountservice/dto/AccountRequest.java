package com.mybank.accountservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class AccountRequest {
    @NotNull
    private Long userId;

    @NotBlank
    private String accountType;

    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal initialDeposit;
}
