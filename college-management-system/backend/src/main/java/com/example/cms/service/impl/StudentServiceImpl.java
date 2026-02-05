package com.example.cms.service.impl;

import com.example.cms.dto.StudentDto;
import com.example.cms.entity.Course;
import com.example.cms.entity.Student;
import com.example.cms.exception.ResourceNotFoundException;
import com.example.cms.repository.CourseRepository;
import com.example.cms.repository.StudentRepository;
import com.example.cms.service.StudentService;
import com.example.cms.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Override
    public StudentDto create(StudentDto dto) {
        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", dto.getCourseId()));

        Student student = Mapper.toStudent(dto, course);
        Student saved = studentRepository.save(student);
        return Mapper.toStudentDto(saved);
    }

    @Override
    public StudentDto getByRollNumber(String rollNumber) {
        Student student = studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "rollNumber", rollNumber));
        return Mapper.toStudentDto(student);
    }

    @Override
    public List<StudentDto> getAll() {
        return studentRepository.findAll().stream()
                .map(Mapper::toStudentDto).toList();
    }
}
