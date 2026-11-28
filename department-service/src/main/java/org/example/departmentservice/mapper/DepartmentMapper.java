package org.example.departmentservice.mapper;

import org.example.departmentservice.dto.DepartmentRequest;
import org.example.departmentservice.dto.DepartmentResponse;
import org.example.departmentservice.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentRequest request) {
        Department department = new Department();

        department.setDepartmentName(request.departmentName());
        department.setHOD(request.HOD());
        department.setLocation(request.location());
        department.setNbaAccredited(request.isNbaAccredited());

        return department;
    }

    public void update(Department department, DepartmentRequest request) {
        department.setDepartmentName(request.departmentName());
        department.setHOD(request.HOD());
        department.setLocation(request.location());
        department.setNbaAccredited(request.isNbaAccredited());
    }

    public DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(
                department.getDepartmentId(),
                department.getDepartmentName(),
                department.getHOD(),
                department.getLocation(),
                department.isNbaAccredited()
        );
    }

}
