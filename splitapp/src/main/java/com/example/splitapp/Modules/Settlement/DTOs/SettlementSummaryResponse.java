package com.example.splitapp.Modules.Settlement.DTOs;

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
public class SettlementSummaryResponse {
    private BigDecimal totalExpenses;
    private BigDecimal serviceChargePct;
    private BigDecimal serviceChargeAmount;
    private List<DebtTransfer> settlements;
}
