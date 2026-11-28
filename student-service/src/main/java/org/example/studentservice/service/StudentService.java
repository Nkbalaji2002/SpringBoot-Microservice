package org.example.studentservice.service;

import org.example.studentservice.dto.StudentDetailsResponse;
import org.example.studentservice.dto.StudentRequest;
import org.example.studentservice.dto.StudentResponse;

import java.util.List;
import java.util.UUID;

public interface StudentService {

    StudentResponse create(StudentRequest studentRequest);

    List<StudentResponse> getAll();

    StudentResponse getById(UUID id);

    StudentResponse update(UUID id, StudentRequest studentRequest);

    void delete(UUID id);

    StudentDetailsResponse getStudentDetails(UUID id);
}
