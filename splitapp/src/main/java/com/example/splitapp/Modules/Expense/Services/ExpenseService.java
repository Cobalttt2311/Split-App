package com.example.splitapp.Modules.Expense.Services;

import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
import com.example.splitapp.Modules.BillGroup.Model.Participant;
import com.example.splitapp.Modules.BillGroup.Repositories.BillGroupRepository;
import com.example.splitapp.Modules.BillGroup.Repositories.ParticipantRepository;
import com.example.splitapp.Modules.Expense.DTOs.AddExpenseRequest;
import com.example.splitapp.Modules.Expense.Model.Expense;
import com.example.splitapp.Modules.Expense.Repositories.ExpenseRepository;
import com.example.splitapp.Modules.Expense.Services.Interfaces.IExpenseService;
import com.example.splitapp.Utils.Messages.ErrorMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService implements IExpenseService {
    private final ExpenseRepository expenseRepository;
    private final BillGroupRepository billGroupRepository;
    private final ParticipantRepository participantRepository;

    @Override
    @Transactional
    public Expense addExpense(Long billGroupId, AddExpenseRequest request) {
        BillGroup billGroup = billGroupRepository.findById(billGroupId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessage.GROUP_NOT_FOUND));

        
        Participant paidBy = participantRepository.findById(request.getPaidById())
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessage.PARTICIPANT_NOT_FOUND));

        if (!paidBy.getBillGroup().getId().equals(billGroupId)) {
            throw new IllegalArgumentException(ErrorMessage.PARTICIPANT_NOT_IN_GROUP);
        }

        
        List<Participant> sharedWith = new ArrayList<>();
        for (Long id : request.getSharedWithIds()) {
            Participant p = participantRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException(ErrorMessage.PARTICIPANT_NOT_FOUND));
            if (!p.getBillGroup().getId().equals(billGroupId)) {
                throw new IllegalArgumentException(ErrorMessage.PARTICIPANT_NOT_IN_GROUP);
            }
            sharedWith.add(p);
        }

        Expense expense = Expense.builder()
                .description(request.getDescription())
                .amount(request.getAmount())
                .paidBy(paidBy)
                .sharedWith(sharedWith)
                .billGroup(billGroup)
                .build();

        return expenseRepository.save(expense);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Expense> getExpensesByGroupId(Long billGroupId) {
        if (!billGroupRepository.existsById(billGroupId)) {
            throw new IllegalArgumentException(ErrorMessage.GROUP_NOT_FOUND);
        }
        return expenseRepository.findByBillGroupId(billGroupId);
    }
}
