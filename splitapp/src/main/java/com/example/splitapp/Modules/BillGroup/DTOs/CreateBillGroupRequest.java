package com.example.splitapp.Modules.BillGroup.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class CreateBillGroupRequest {
    @NotBlank(message = "Group name must not be blank")
    private String name;

    @NotEmpty(message = "At least one participant is required")
    private List<String> participants;
}
