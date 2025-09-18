package com.bkacad.thuchanh.service_quanly_congviec.controller;

import com.bkacad.thuchanh.service_quanly_congviec.dto.ResponseDto;
import com.bkacad.thuchanh.service_quanly_congviec.dto.request.ProjectRequestDto;
import com.bkacad.thuchanh.service_quanly_congviec.dto.response.ProjectResponseDto;
import com.bkacad.thuchanh.service_quanly_congviec.services.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectService projectService;

    // POST - Tạo mới dự án
    @PostMapping
    public ResponseEntity<ResponseDto<ProjectResponseDto>> createProject(@RequestBody ProjectRequestDto dto) {
        ProjectResponseDto responseDto = projectService.createProject(dto);
        return ResponseEntity.ok(new ResponseDto<>(200, "Tạo dự án thành công", responseDto));
    }

    // GET - Lấy danh sách dự án
    @GetMapping
    public ResponseEntity<ResponseDto<List<ProjectResponseDto>>> getAllProjects() {
        List<ProjectResponseDto> list = projectService.getAllProjects();
        return ResponseEntity.ok(new ResponseDto<>(200, "Lấy danh sách dự án thành công", list));
    }

    // PUT - Cập nhật thông tin dự án
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDto<ProjectResponseDto>> updateProject(
            @PathVariable Long id,
            @RequestBody ProjectRequestDto dto) {
        ProjectResponseDto updated = projectService.updateProject(id, dto);
        return ResponseEntity.ok(new ResponseDto<>(200, "Cập nhật dự án thành công", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto<Boolean>> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok(new ResponseDto<>(200, "Xóa dự án thành công", null));
    }
}
//    public ResponseDto<Project> createProject(@RequestBody ProjectDto dto) {
//        Project createdProject = projectService.createProject(dto);
//        ResponseDto<Project> responseDto = new ResponseDto<>(200,"",createdProject);
//        return responseDto;
//    }