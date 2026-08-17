package com.example.splitapp.Modules.Settlement.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DebtTransfer {
    private String debtorName;
    private String creditorName;
    private BigDecimal amount;
}
