package org.example.departmentservice.service;

import org.example.departmentservice.dto.DepartmentRequest;
import org.example.departmentservice.dto.DepartmentResponse;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {

    DepartmentResponse create(DepartmentRequest request);

    DepartmentResponse getById(UUID id);

    List<DepartmentResponse> getAll();

    DepartmentResponse update(UUID id, DepartmentRequest request);

    void delete(UUID id);

}
