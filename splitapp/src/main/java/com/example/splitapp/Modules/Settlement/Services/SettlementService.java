    package com.example.splitapp.Modules.Settlement.Services;

    import java.math.BigDecimal;
    import java.math.RoundingMode;
    import java.util.ArrayList;
    import java.util.HashMap;
    import java.util.List;
    import java.util.Map;

    import org.springframework.stereotype.Service;
    import org.springframework.transaction.annotation.Transactional;

    import com.example.splitapp.Helper.ServiceChargeCalculator;
    import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
    import com.example.splitapp.Modules.BillGroup.Model.Participant;
    import com.example.splitapp.Modules.BillGroup.Repositories.BillGroupRepository;
    import com.example.splitapp.Modules.Expense.Model.Expense;
    import com.example.splitapp.Modules.Settlement.DTOs.DebtTransfer;
    import com.example.splitapp.Modules.Settlement.DTOs.SettlementSummaryResponse;
    import com.example.splitapp.Modules.Settlement.Services.Interfaces.ISettlementService;
    import com.example.splitapp.Utils.Messages.ErrorMessage;

    import lombok.RequiredArgsConstructor;

    @Service
    @RequiredArgsConstructor
    public class SettlementService implements ISettlementService {
        private final BillGroupRepository billGroupRepository;
        private final ServiceChargeCalculator serviceChargeCalculator;

        @SuppressWarnings("null")
        @Override
        @Transactional(readOnly = true)
        public SettlementSummaryResponse calculateSettlement(Long billGroupId, String githubUsername) {
            BillGroup billGroup = billGroupRepository.findById(billGroupId)
                    .orElseThrow(() -> new IllegalArgumentException(ErrorMessage.GROUP_NOT_FOUND));

            List<Participant> participants = billGroup.getParticipants();
            List<Expense> expenses = billGroup.getExpenses();

            BigDecimal totalExpenses = BigDecimal.ZERO;
            if (expenses != null) {
                for (Expense expense : expenses) {
                    if (expense.getAmount() != null) {
                        totalExpenses = totalExpenses.add(expense.getAmount());
                    }
                }
            }

            List<DebtTransfer> settlements = new ArrayList<>();

            if (!participants.isEmpty() && !expenses.isEmpty()) {
                Map<Participant, BigDecimal> balances = new HashMap<>();
                for (Participant p : participants) {
                    balances.put(p, BigDecimal.ZERO);
                }

                for (Expense expense : expenses) {
                    BigDecimal amount = expense.getAmount();
                    Participant payer = expense.getPaidBy();
                    List<Participant> sharedWith = expense.getSharedWith();

                    if (sharedWith == null || sharedWith.isEmpty()) {
                        continue;
                    }

                    balances.put(payer, balances.get(payer).add(amount));

                    BigDecimal count = BigDecimal.valueOf(sharedWith.size());
                    BigDecimal share = amount.divide(count, 4, RoundingMode.HALF_UP);

                    for (Participant p : sharedWith) {
                        balances.put(p, balances.get(p).subtract(share));
                    }
                }

                List<Map.Entry<Participant, BigDecimal>> debtors = new ArrayList<>();
                List<Map.Entry<Participant, BigDecimal>> creditors = new ArrayList<>();

                for (Map.Entry<Participant, BigDecimal> entry : balances.entrySet()) {
                    BigDecimal bal = entry.getValue().setScale(4, RoundingMode.HALF_UP);
                    if (bal.compareTo(BigDecimal.ZERO) < 0) {
                        debtors.add(entry);
                    } else if (bal.compareTo(BigDecimal.ZERO) > 0) {
                        creditors.add(entry);
                    }
                }

                debtors.sort((a, b) -> a.getValue().compareTo(b.getValue()));
                creditors.sort((a, b) -> b.getValue().compareTo(a.getValue()));

                int dIdx = 0;
                int cIdx = 0;

                while (dIdx < debtors.size() && cIdx < creditors.size()) {
                    Map.Entry<Participant, BigDecimal> debtor = debtors.get(dIdx);
                    Map.Entry<Participant, BigDecimal> creditor = creditors.get(cIdx);

                    BigDecimal debtVal = debtor.getValue().abs();
                    BigDecimal creditVal = creditor.getValue();

                    BigDecimal transferAmt = debtVal.min(creditVal);

                    if (transferAmt.setScale(2, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0) {
                        settlements.add(DebtTransfer.builder()
                                .debtorName(debtor.getKey().getName())
                                .creditorName(creditor.getKey().getName())
                                .amount(transferAmt.setScale(2, RoundingMode.HALF_UP))
                                .build());
                    }

                    debtor.setValue(debtor.getValue().add(transferAmt));
                    creditor.setValue(creditor.getValue().subtract(transferAmt));

                    if (debtor.getValue().setScale(2, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) == 0) {
                        dIdx++;
                    }
                    if (creditor.getValue().setScale(2, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) == 0) {
                        cIdx++;
                    }
                }
            }

            BigDecimal pct = serviceChargeCalculator.calculatePercentage(githubUsername);
            BigDecimal chargeAmount = serviceChargeCalculator.calculateAmount(totalExpenses, pct);

            return SettlementSummaryResponse.builder()
                    .totalExpenses(totalExpenses.setScale(2, RoundingMode.HALF_UP))
                    .serviceChargePct(pct.setScale(2, RoundingMode.HALF_UP))
                    .serviceChargeAmount(chargeAmount.setScale(2, RoundingMode.HALF_UP))
                    .settlements(settlements)
                    .build();
        }
    }
