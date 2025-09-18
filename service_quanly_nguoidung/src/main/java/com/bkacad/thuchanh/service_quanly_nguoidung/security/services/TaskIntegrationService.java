package com.bkacad.thuchanh.service_quanly_nguoidung.security.services;

import com.bkacad.thuchanh.service_quanly_nguoidung.client.TaskServiceClient;
import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.TaskDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class TaskIntegrationService {
    private final TaskServiceClient taskClient;

    public TaskDto fetchTask(Long id) {
        var res = taskClient.getTaskById(id);
        if (res == null || res.getData() == null) throw new RuntimeException("Task not found");
        return res.getData();
    }
}
