package org.example.studentservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.studentservice.dto.StudentDetailsResponse;
import org.example.studentservice.dto.StudentRequest;
import org.example.studentservice.dto.StudentResponse;
import org.example.studentservice.entity.Student;
import org.example.studentservice.exception.DuplicateResourceException;
import org.example.studentservice.exception.ResourceNotFoundException;
import org.example.studentservice.feign.DepartmentClient;
import org.example.studentservice.mapper.StudentMapper;
import org.example.studentservice.repository.StudentRepository;
import org.example.studentservice.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;
    private final DepartmentClient departmentClient;

    @Override
    @Transactional
    public StudentResponse create(StudentRequest studentRequest) {
        if (repository.existsByEmail(studentRequest.email())) {
            throw new DuplicateResourceException("Student Email already found : " + studentRequest.email());
        }

        UUID departmentId = studentRequest.departmentId();
        departmentClient.getDepartmentById(departmentId);

        Student student = repository.save(mapper.toEntity(studentRequest));
        return mapper.toResponse(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(UUID id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + id));

        return mapper.toResponse(student);
    }

    @Override
    public StudentResponse update(UUID id, StudentRequest studentRequest) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + id));

        /*
         * Duplicate Mail Check
         * */
        if (repository.existsByEmail(studentRequest.email()) && !student.getEmail().equals(studentRequest.email())) {
            throw new DuplicateResourceException("Student already exists with email : " + studentRequest.email());
        }

        mapper.update(student, studentRequest);
        return mapper.toResponse(repository.save(student));
    }

    @Override
    public void delete(UUID id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id : " + id));

        repository.delete(student);
    }

    @Override
    public StudentDetailsResponse getStudentDetails(UUID id) {
        StudentResponse studentResponse = getById(id);

        return new StudentDetailsResponse(
                studentResponse.id(),
                studentResponse.name(),
                studentResponse.email(),
                Objects.requireNonNull(departmentClient.getDepartmentById(studentResponse.departmentId()).getBody()).data()
        );
    }
}
