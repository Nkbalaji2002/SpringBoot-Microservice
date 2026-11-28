package org.example.studentservice.feign;

import org.example.studentservice.dto.DepartmentDTO;
import org.example.studentservice.payload.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient("DEPARTMENT-SERVICE")
public interface DepartmentClient {

    @GetMapping("departments/{id}")
    ResponseEntity<ApiResponse<DepartmentDTO>> getDepartmentById(@PathVariable UUID id);

}
