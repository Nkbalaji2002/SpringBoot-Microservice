package org.example.departmentservice.controller;

import jakarta.validation.Valid;
import org.example.departmentservice.dto.DepartmentRequest;
import org.example.departmentservice.dto.DepartmentResponse;
import org.example.departmentservice.payload.ApiResponse;
import org.example.departmentservice.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentResponse>> createDepartment(@Valid @RequestBody DepartmentRequest request) {
        ApiResponse<DepartmentResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.CREATED.value(),
                "Department Created Successfully!!!",
                departmentService.create(request)
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> getAllDepartments() {
        ApiResponse<List<DepartmentResponse>> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "All Departments Fetched Successfully!!!",
                departmentService.getAll()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getDepartmentById(@PathVariable UUID id) {
        ApiResponse<DepartmentResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Department Fetched Successfully!!!",
                departmentService.getById(id)
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> updateDepartment(@PathVariable UUID id, @Valid @RequestBody DepartmentRequest request) {
        ApiResponse<DepartmentResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Department Updated Successfully!!!",
                departmentService.update(id, request)
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDepartment(@PathVariable UUID id) {
        departmentService.delete(id);

        ApiResponse<String> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Department Removed Successfully!!!",
                null
        );

        return ResponseEntity.ok(response);
    }

}
