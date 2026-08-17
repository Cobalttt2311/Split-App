package com.example.splitapp.Modules.Settlement.Services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.splitapp.Helper.ServiceChargeCalculator;
import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
import com.example.splitapp.Modules.BillGroup.Model.Participant;
import com.example.splitapp.Modules.BillGroup.Repositories.BillGroupRepository;
import com.example.splitapp.Modules.Expense.Model.Expense;
import com.example.splitapp.Modules.Settlement.DTOs.DebtTransfer;
import com.example.splitapp.Modules.Settlement.DTOs.SettlementSummaryResponse;

@ExtendWith(MockitoExtension.class)
public class SettlementServiceTest {

    @Mock
    private BillGroupRepository billGroupRepository;

    @Mock
    private ServiceChargeCalculator serviceChargeCalculator;

    @InjectMocks
    private SettlementService settlementService;

    private BillGroup billGroup;
    private Participant leclerc;
    private Participant hamilton;
    private Participant verstappen;
    private Participant piastri;

    @BeforeEach
    public void setUp() {
        leclerc = Participant.builder().id(1L).name("Leclerc").build();
        hamilton = Participant.builder().id(2L).name("Hamilton").build();
        verstappen = Participant.builder().id(3L).name("Verstappen").build();
        piastri = Participant.builder().id(4L).name("Piastri").build();

        billGroup = BillGroup.builder()
                .id(1L)
                .name("F1 Drivers Trip")
                .participants(new ArrayList<>(Arrays.asList(leclerc, hamilton, verstappen, piastri)))
                .expenses(new ArrayList<>())
                .build();

        leclerc.setBillGroup(billGroup);
        hamilton.setBillGroup(billGroup);
        verstappen.setBillGroup(billGroup);
        piastri.setBillGroup(billGroup);
    }

    @Test
    public void testCalculateSettlement_F1DriversDinner() {
        Expense expense = Expense.builder()
                .id(1L)
                .description("Dinner at Fairmont")
                .amount(new BigDecimal("4000000.00"))
                .paidBy(leclerc)
                .sharedWith(Arrays.asList(leclerc, hamilton, verstappen, piastri))
                .billGroup(billGroup)
                .build();
        billGroup.getExpenses().add(expense);

        when(billGroupRepository.findById(1L)).thenReturn(Optional.of(billGroup));
        when(serviceChargeCalculator.calculatePercentage("Cobalttt2311")).thenReturn(new BigDecimal("0"));
        when(serviceChargeCalculator.calculateAmount(any(), any())).thenReturn(BigDecimal.ZERO);

        SettlementSummaryResponse response = settlementService.calculateSettlement(1L, "Cobalttt2311");

        assertNotNull(response);
        assertEquals(new BigDecimal("4000000.00"), response.getTotalExpenses());
        assertEquals(3, response.getSettlements().size());

        for (DebtTransfer transfer : response.getSettlements()) {
            assertEquals("Leclerc", transfer.getCreditorName());
            assertEquals(new BigDecimal("1000000.00"), transfer.getAmount());
            assertTrue(transfer.getDebtorName().equals("Hamilton") 
                    || transfer.getDebtorName().equals("Verstappen") 
                    || transfer.getDebtorName().equals("Piastri"));
        }
    }

    @Test
    public void testCalculateSettlement_GroupNotFound() {
        when(billGroupRepository.findById(999L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            settlementService.calculateSettlement(999L, "Cobalttt2311");
        });

        assertEquals("Bill group not found.", exception.getMessage());
    }
}
