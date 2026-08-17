package com.example.splitapp.Modules.Expense.DTOs;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class AddExpenseRequest {
    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotNull(message = "PaidBy participant ID is required")
    private Long paidById;

    @NotEmpty(message = "At least one participant is required for splitting")
    private List<Long> sharedWithIds;
}
