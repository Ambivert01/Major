package com.example.cms.util;

import com.example.cms.dto.*;
import com.example.cms.entity.*;

public class Mapper {

    public static Student toStudent(StudentDto dto, Course course) {
        return Student.builder()
                .id(dto.getId())
                .rollNumber(dto.getRollNumber())
                .name(dto.getName())
                .internalMarks(dto.getInternalMarks())
                .externalMarks(dto.getExternalMarks())
                .course(course)
                .build();
    }

    public static StudentDto toStudentDto(Student s) {
        StudentDto dto = new StudentDto();
        dto.setId(s.getId());
        dto.setRollNumber(s.getRollNumber());
        dto.setName(s.getName());
        dto.setInternalMarks(s.getInternalMarks());
        dto.setExternalMarks(s.getExternalMarks());
        dto.setCourseId(s.getCourse() != null ? s.getCourse().getId() : null);
        return dto;
    }

    public static Course toCourse(CourseDto dto) {
        return Course.builder()
                .id(dto.getId())
                .code(dto.getCode())
                .name(dto.getName())
                .credits(dto.getCredits())
                .build();
    }

    public static CourseDto toCourseDto(Course c) {
        CourseDto dto = new CourseDto();
        dto.setId(c.getId());
        dto.setCode(c.getCode());
        dto.setName(c.getName());
        dto.setCredits(c.getCredits());
        return dto;
    }

    public static FeeDto toFeeDto(Fee f) {
        FeeDto dto = new FeeDto();
        dto.setId(f.getId());
        dto.setStudentId(f.getStudent().getId());
        dto.setTotalFee(f.getTotalFee());
        dto.setPaidAmount(f.getPaidAmount());
        dto.setBalanceAmount(f.getBalanceAmount());
        return dto;
    }
}
