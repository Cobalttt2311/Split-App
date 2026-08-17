package com.example.splitapp.Modules.BillGroup.Mappers;

import com.example.splitapp.Modules.BillGroup.DTOs.BillGroupResponse;
import com.example.splitapp.Modules.BillGroup.DTOs.ParticipantResponse;
import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
import com.example.splitapp.Modules.BillGroup.Model.Participant;
import org.springframework.stereotype.Component;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BillGroupMapper {

    public ParticipantResponse toParticipantResponse(Participant participant) {
        if (participant == null) return null;
        return ParticipantResponse.builder()
                .id(participant.getId())
                .name(participant.getName())
                .build();
    }

    public BillGroupResponse toBillGroupResponse(BillGroup billGroup) {
        if (billGroup == null) return null;
        
        List<ParticipantResponse> participants = billGroup.getParticipants() == null 
                ? Collections.emptyList() 
                : billGroup.getParticipants().stream()
                    .map(this::toParticipantResponse)
                    .collect(Collectors.toList());

        return BillGroupResponse.builder()
                .id(billGroup.getId())
                .name(billGroup.getName())
                .participants(participants)
                .build();
    }
}
