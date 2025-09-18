package com.bkacad.thuchanh.service_quanly_nguoidung.client;

import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.ApiEnvelope;
import com.bkacad.thuchanh.service_quanly_nguoidung.dto.response.TaskDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "service-quanly-congviec",
        configuration = com.bkacad.thuchanh.service_quanly_nguoidung.config.FeignAuthConfig.class
)
public interface TaskServiceClient {
    @GetMapping("/api/tasks/{id}")
    ApiEnvelope<TaskDto> getTaskById(@PathVariable("id") Long id);

    @PostMapping("/api/tasks")
    ApiEnvelope<TaskDto> createTask(@RequestBody TaskDto request);
}

