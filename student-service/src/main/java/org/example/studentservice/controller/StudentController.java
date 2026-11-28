package org.example.studentservice.controller;

import jakarta.validation.Valid;
import org.example.studentservice.dto.StudentDetailsResponse;
import org.example.studentservice.dto.StudentRequest;
import org.example.studentservice.dto.StudentResponse;
import org.example.studentservice.payload.ApiResponse;
import org.example.studentservice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(@Valid @RequestBody StudentRequest studentRequest) {
        ApiResponse<StudentResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.CREATED.value(),
                "Student Created Successfully!!!",
                studentService.create(studentRequest)
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAllStudents() {
        ApiResponse<List<StudentResponse>> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "All Students Fetched Successfully!!!",
                studentService.getAll()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(@PathVariable UUID id) {
        ApiResponse<StudentResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Student Created Successfully!!!",
                studentService.getById(id)
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(@PathVariable UUID id,
                                                                      @Valid @RequestBody StudentRequest studentRequest) {
        ApiResponse<StudentResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Student Updated Successfully!!!",
                studentService.update(id, studentRequest)
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteStudent(@PathVariable UUID id) {
        studentService.delete(id);

        ApiResponse<String> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Student Removed Successfully!!!",
                null
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/details/{id}")
    public ResponseEntity<ApiResponse<StudentDetailsResponse>> getStudentDetails(@PathVariable UUID id) {
        ApiResponse<StudentDetailsResponse> response = new ApiResponse<>(
                Instant.now(),
                HttpStatus.OK.value(),
                "Student with details Fetched Successfully!!!",
                studentService.getStudentDetails(id)
        );

        return ResponseEntity.ok(response);
    }
}
