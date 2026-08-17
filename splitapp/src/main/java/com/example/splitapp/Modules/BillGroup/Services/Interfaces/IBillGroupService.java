package com.example.splitapp.Modules.BillGroup.Services.Interfaces;

import com.example.splitapp.Modules.BillGroup.DTOs.CreateBillGroupRequest;
import com.example.splitapp.Modules.BillGroup.Model.BillGroup;

public interface IBillGroupService {
    BillGroup createBillGroup(CreateBillGroupRequest request);

    BillGroup getBillGroupById(Long id);
}
