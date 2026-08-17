package com.example.splitapp.Modules.Expense.DTOs;

import com.example.splitapp.Modules.BillGroup.DTOs.ParticipantResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseResponse {
    private Long id;
    private String description;
    private BigDecimal amount;
    private ParticipantResponse paidBy;
    private List<ParticipantResponse> sharedWith;
}
