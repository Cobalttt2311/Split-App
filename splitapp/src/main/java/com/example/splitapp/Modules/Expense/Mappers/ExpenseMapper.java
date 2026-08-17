package com.example.splitapp.Modules.Expense.Mappers;

import com.example.splitapp.Modules.BillGroup.DTOs.ParticipantResponse;
import com.example.splitapp.Modules.BillGroup.Mappers.BillGroupMapper;
import com.example.splitapp.Modules.Expense.DTOs.ExpenseResponse;
import com.example.splitapp.Modules.Expense.Model.Expense;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ExpenseMapper {
    private final BillGroupMapper billGroupMapper;

    public ExpenseResponse toExpenseResponse(Expense expense) {
        if (expense == null) return null;

        ParticipantResponse paidBy = billGroupMapper.toParticipantResponse(expense.getPaidBy());
        
        List<ParticipantResponse> sharedWith = expense.getSharedWith() == null
                ? Collections.emptyList()
                : expense.getSharedWith().stream()
                    .map(billGroupMapper::toParticipantResponse)
                    .collect(Collectors.toList());

        return ExpenseResponse.builder()
                .id(expense.getId())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .paidBy(paidBy)
                .sharedWith(sharedWith)
                .build();
    }
}
