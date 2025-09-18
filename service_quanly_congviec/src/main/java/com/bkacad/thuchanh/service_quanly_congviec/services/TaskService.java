package com.bkacad.thuchanh.service_quanly_congviec.services;

import com.bkacad.thuchanh.service_quanly_congviec.client.UserServiceClient;
import com.bkacad.thuchanh.service_quanly_congviec.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final UserServiceClient userClient;

    public UserResponseDto verifyAssignee(Long userId) {
        var res = userClient.getUserById(userId);
        if (res == null || res.getData() == null) throw new RuntimeException("User not found");
        return res.getData();
    }
}
