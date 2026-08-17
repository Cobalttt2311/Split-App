package com.example.splitapp.Modules.Expense.Services.Interfaces;

import com.example.splitapp.Modules.Expense.DTOs.AddExpenseRequest;
import com.example.splitapp.Modules.Expense.Model.Expense;
import java.util.List;

public interface IExpenseService {
    Expense addExpense(Long billGroupId, AddExpenseRequest request);
    List<Expense> getExpensesByGroupId(Long billGroupId);
}
