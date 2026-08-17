package com.example.splitapp.Modules.Settlement.Services.Interfaces;

import com.example.splitapp.Modules.Settlement.DTOs.SettlementSummaryResponse;

public interface ISettlementService {
    SettlementSummaryResponse calculateSettlement(Long billGroupId, String githubUsername);
}
