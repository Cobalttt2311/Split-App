package com.example.splitapp.Modules.Expense.Repositories;

import com.example.splitapp.Modules.Expense.Model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByBillGroupId(Long billGroupId);
}
