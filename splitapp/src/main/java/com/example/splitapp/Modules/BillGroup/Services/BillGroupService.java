package com.example.splitapp.Modules.BillGroup.Services;

import com.example.splitapp.Modules.BillGroup.DTOs.CreateBillGroupRequest;
import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
import com.example.splitapp.Modules.BillGroup.Model.Participant;
import com.example.splitapp.Modules.BillGroup.Repositories.BillGroupRepository;
import com.example.splitapp.Modules.BillGroup.Services.Interfaces.IBillGroupService;
import com.example.splitapp.Utils.Messages.ErrorMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BillGroupService implements IBillGroupService {
    private final BillGroupRepository billGroupRepository;

    @Override
    @Transactional
    public BillGroup createBillGroup(CreateBillGroupRequest request) {
        BillGroup billGroup = BillGroup.builder()
                .name(request.getName())
                .build();

        for (String name : request.getParticipants()) {
            Participant p = Participant.builder()
                    .name(name)
                    .billGroup(billGroup)
                    .build();
            billGroup.getParticipants().add(p);
        }

        return billGroupRepository.save(billGroup);
    }

    @Override
    @Transactional(readOnly = true)
    public BillGroup getBillGroupById(Long id) {
        return billGroupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessage.GROUP_NOT_FOUND));
    }
}
