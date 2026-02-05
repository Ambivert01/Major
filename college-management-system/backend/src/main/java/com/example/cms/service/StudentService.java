package com.example.cms.service;

import com.example.cms.dto.StudentDto;

import java.util.List;

public interface StudentService {
    StudentDto create(StudentDto dto);
    StudentDto getByRollNumber(String rollNumber);
    List<StudentDto> getAll();
}
