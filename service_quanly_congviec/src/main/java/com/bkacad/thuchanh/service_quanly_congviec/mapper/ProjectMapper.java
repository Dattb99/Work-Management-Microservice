package com.bkacad.thuchanh.service_quanly_congviec.mapper;

import com.bkacad.thuchanh.service_quanly_congviec.dto.request.ProjectRequestDto;
import com.bkacad.thuchanh.service_quanly_congviec.dto.response.ProjectResponseDto;
import com.bkacad.thuchanh.service_quanly_congviec.model.Project;
import org.modelmapper.ModelMapper;

public class ProjectMapper {
    private static final ModelMapper modelMapper = new ModelMapper();

    public static Project toEntity(ProjectRequestDto dto) {
        return modelMapper.map(dto, Project.class);
    }

    public static ProjectResponseDto toDto(Project entity) {
        return modelMapper.map(entity, ProjectResponseDto.class);
    }

    public static void updateEntity(ProjectRequestDto dto, Project entity) {
        modelMapper.map(dto, entity);
    }
}
