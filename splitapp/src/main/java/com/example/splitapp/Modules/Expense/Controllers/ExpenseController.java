package com.example.splitapp.Modules.Expense.Controllers;

import com.example.splitapp.Modules.Expense.DTOs.AddExpenseRequest;
import com.example.splitapp.Modules.Expense.DTOs.ExpenseResponse;
import com.example.splitapp.Modules.Expense.Mappers.ExpenseMapper;
import com.example.splitapp.Modules.Expense.Model.Expense;
import com.example.splitapp.Modules.Expense.Services.Interfaces.IExpenseService;
import com.example.splitapp.Utils.Messages.SuccessMessage;
import com.example.splitapp.Utils.Responses.BaseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/groups/{groupId}/expenses")
@RequiredArgsConstructor
public class ExpenseController {
    private final IExpenseService expenseService;
    private final ExpenseMapper expenseMapper;

    @PostMapping
    public ResponseEntity<BaseResponse<ExpenseResponse>> addExpense(
            @PathVariable Long groupId,
            @Valid @RequestBody AddExpenseRequest request) {
        Expense expense = expenseService.addExpense(groupId, request);
        ExpenseResponse responseData = expenseMapper.toExpenseResponse(expense);
        BaseResponse<ExpenseResponse> response = new BaseResponse<>(true, SuccessMessage.EXPENSE_ADDED, responseData);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<ExpenseResponse>>> getExpenses(@PathVariable Long groupId) {
        List<Expense> expenses = expenseService.getExpensesByGroupId(groupId);
        List<ExpenseResponse> responseData = expenses.stream()
                .map(expenseMapper::toExpenseResponse)
                .collect(Collectors.toList());
        BaseResponse<List<ExpenseResponse>> response = new BaseResponse<>(true, "Expenses retrieved successfully.", responseData);
        return ResponseEntity.ok(response);
    }
}
