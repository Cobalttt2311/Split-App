package com.example.splitapp.Modules.BillGroup.Controllers;

import com.example.splitapp.Modules.BillGroup.DTOs.CreateBillGroupRequest;
import com.example.splitapp.Modules.BillGroup.DTOs.BillGroupResponse;
import com.example.splitapp.Modules.BillGroup.Model.BillGroup;
import com.example.splitapp.Modules.BillGroup.Mappers.BillGroupMapper;
import com.example.splitapp.Modules.BillGroup.Services.Interfaces.IBillGroupService;
import com.example.splitapp.Utils.Responses.BaseResponse;
import com.example.splitapp.Utils.Messages.SuccessMessage;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class BillGroupController {
    private final IBillGroupService billGroupService;
    private final BillGroupMapper billGroupMapper;

    @PostMapping
    public ResponseEntity<BaseResponse<BillGroupResponse>> createGroup(@Valid @RequestBody CreateBillGroupRequest request) {
        BillGroup createdGroup = billGroupService.createBillGroup(request);
        BillGroupResponse responseData = billGroupMapper.toBillGroupResponse(createdGroup);
        BaseResponse<BillGroupResponse> response = new BaseResponse<>(true, SuccessMessage.GROUP_CREATED, responseData);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<BillGroupResponse>> getGroup(@PathVariable Long id) {
        BillGroup group = billGroupService.getBillGroupById(id);
        BillGroupResponse responseData = billGroupMapper.toBillGroupResponse(group);
        BaseResponse<BillGroupResponse> response = new BaseResponse<>(true, SuccessMessage.GROUP_RETRIEVED, responseData);
        return ResponseEntity.ok(response);
    }
}
