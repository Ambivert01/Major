package com.example.cms.service;

import com.example.cms.dto.CourseDto;

import java.util.List;

public interface CourseService {
    CourseDto create(CourseDto dto);
    List<CourseDto> getAll();
}
