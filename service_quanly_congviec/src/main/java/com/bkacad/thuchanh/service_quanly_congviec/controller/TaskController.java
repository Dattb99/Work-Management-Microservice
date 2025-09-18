package com.bkacad.thuchanh.service_quanly_congviec.controller;



import com.bkacad.thuchanh.service_quanly_congviec.dto.response.ApiEnvelope;
import com.bkacad.thuchanh.service_quanly_congviec.dto.response.TaskDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @GetMapping("/{id}")
    public ApiEnvelope<TaskDto> getTask(@PathVariable Long id) {
        return new ApiEnvelope<>(200, "OK", new TaskDto(id, "Demo Task " + id, "OPEN"));
    }

    @PostMapping
    public ApiEnvelope<TaskDto> create(@RequestBody TaskDto dto) {
        dto.setId(999L);
        return new ApiEnvelope<>(200, "Created", dto);
//        taskEventPublisher.publishTaskCreated(dto.getId(), dto.getTitle());

    }
}

