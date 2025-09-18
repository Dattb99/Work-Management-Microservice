package com.bkacad.thuchanh.service_quanly_nguoidung.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiEnvelope<T> {
    private int status;
    private String message;
    private T data;
}

