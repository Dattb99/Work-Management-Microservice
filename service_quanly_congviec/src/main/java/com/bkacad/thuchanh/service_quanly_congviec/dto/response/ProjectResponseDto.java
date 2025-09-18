package com.bkacad.thuchanh.service_quanly_congviec.dto.response;

import com.bkacad.thuchanh.service_quanly_congviec.model.Status;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class ProjectResponseDto {
    private Long id;
    private String name;
    private String description;
    private Integer managerId;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
