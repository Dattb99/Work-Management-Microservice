package com.bkacad.thuchanh.service_quanly_congviec.services;

import com.bkacad.thuchanh.service_quanly_congviec.dto.request.ProjectRequestDto;
import com.bkacad.thuchanh.service_quanly_congviec.dto.response.ProjectResponseDto;

import java.util.List;


public interface ProjectService {
    ProjectResponseDto createProject(ProjectRequestDto dto);
    List<ProjectResponseDto> getAllProjects();
    ProjectResponseDto updateProject(Long id, ProjectRequestDto dto);
    boolean deleteProject(Long id);
}
