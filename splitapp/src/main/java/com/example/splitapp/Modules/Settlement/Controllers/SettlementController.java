package com.example.splitapp.Modules.Settlement.Controllers;

import com.example.splitapp.Modules.Settlement.DTOs.SettlementSummaryResponse;
import com.example.splitapp.Modules.Settlement.Services.Interfaces.ISettlementService;
import com.example.splitapp.Utils.Messages.SuccessMessage;
import com.example.splitapp.Utils.Responses.BaseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/groups/{groupId}/settlements")
@RequiredArgsConstructor
public class SettlementController {
    private final ISettlementService settlementService;

    @GetMapping
    public ResponseEntity<BaseResponse<SettlementSummaryResponse>> getSettlement(
            @PathVariable Long groupId,
            @RequestParam String githubUsername) {
        SettlementSummaryResponse responseData = settlementService.calculateSettlement(groupId, githubUsername);
        BaseResponse<SettlementSummaryResponse> response = new BaseResponse<>(
                true,
                SuccessMessage.SETTLEMENT_RETRIEVED,
                responseData
        );
        return ResponseEntity.ok(response);
    }
}
