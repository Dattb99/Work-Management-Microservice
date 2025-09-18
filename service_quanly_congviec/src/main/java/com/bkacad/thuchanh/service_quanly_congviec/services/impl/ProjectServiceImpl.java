package com.bkacad.thuchanh.service_quanly_congviec.services.impl;

import com.bkacad.thuchanh.service_quanly_congviec.dto.request.ProjectRequestDto;
import com.bkacad.thuchanh.service_quanly_congviec.dto.response.ProjectResponseDto;
import com.bkacad.thuchanh.service_quanly_congviec.mapper.ProjectMapper;
import com.bkacad.thuchanh.service_quanly_congviec.model.Project;
import com.bkacad.thuchanh.service_quanly_congviec.repository.ProjectRepository;
import com.bkacad.thuchanh.service_quanly_congviec.services.ProjectService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService {
//    @Autowired
//    private ProjectRepository projectRepository;
//
//    @Autowired
//    private ProjectMapper projectMapper;

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository repository) {
        this.projectRepository = repository;
    }

    @Override
    public ProjectResponseDto createProject(ProjectRequestDto dto) {
        Project p = ProjectMapper.toEntity(dto);
        Project saved = projectRepository.save(p);
        return ProjectMapper.toDto(saved);
    }

    @Override
    public List<ProjectResponseDto> getAllProjects() {
        List<Project> list = projectRepository.findAll();
        return list.stream()
                .map(ProjectMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponseDto updateProject(Long id, ProjectRequestDto dto) {
        Optional<Project> optional = projectRepository.findById(id);
        if (optional.isPresent()) {
            Project existing = optional.get();
            existing.setName(dto.getName());
            existing.setDescription(dto.getDescription());
            existing.setManagerId(dto.getManagerId());
            existing.setStatus(dto.getStatus());
            Project updated = projectRepository.save(existing);
            return ProjectMapper.toDto(updated);
        } else {
            return null;
        }
    }

    @Override
    public boolean deleteProject(Long id) {
        if (projectRepository.existsById(id)) {
            projectRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
