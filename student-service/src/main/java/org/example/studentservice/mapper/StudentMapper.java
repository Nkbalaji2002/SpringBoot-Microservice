package org.example.studentservice.mapper;

import org.example.studentservice.dto.StudentRequest;
import org.example.studentservice.dto.StudentResponse;
import org.example.studentservice.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequest studentRequest) {
        Student student = new Student();

        student.setName(studentRequest.name());
        student.setEmail(studentRequest.email());
        student.setDepartmentId(studentRequest.departmentId());

        return student;
    }

    public void update(Student student, StudentRequest studentRequest) {
        student.setName(studentRequest.name());
        student.setEmail(studentRequest.email());
        student.setDepartmentId(studentRequest.departmentId());
    }

    public StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getDepartmentId()
        );
    }

}
