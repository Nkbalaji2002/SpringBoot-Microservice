package org.example.departmentservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.departmentservice.dto.DepartmentRequest;
import org.example.departmentservice.dto.DepartmentResponse;
import org.example.departmentservice.entity.Department;
import org.example.departmentservice.exception.ResourceNotFoundException;
import org.example.departmentservice.mapper.DepartmentMapper;
import org.example.departmentservice.repository.DepartmentRepository;
import org.example.departmentservice.service.DepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;

    @Override
    @Transactional
    public DepartmentResponse create(DepartmentRequest request) {
        Department department = repository.save(mapper.toEntity(request));
        return mapper.toResponse(department);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getById(UUID id) {
        Department department = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + id));

        return mapper.toResponse(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAll() {
        return repository.findAll()
                .stream().map(mapper::toResponse).toList();
    }

    @Override
    public DepartmentResponse update(UUID id, DepartmentRequest request) {
        Department department = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + id));

        mapper.update(department, request);
        return mapper.toResponse(repository.save(department));
    }

    @Override
    public void delete(UUID id) {
        Department department = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id : " + id));

        repository.delete(department);
    }
}
