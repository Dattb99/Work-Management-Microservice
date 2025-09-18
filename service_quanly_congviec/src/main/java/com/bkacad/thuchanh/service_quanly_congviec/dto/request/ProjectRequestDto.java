package com.bkacad.thuchanh.service_quanly_congviec.dto.request;

import com.bkacad.thuchanh.service_quanly_congviec.model.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectRequestDto {
    private String name;
    private String description;
    private Integer managerId;
    private Status status;
}

