package com.example.cms.service.impl;

import com.example.cms.dto.CourseDto;
import com.example.cms.entity.Course;
import com.example.cms.repository.CourseRepository;
import com.example.cms.service.CourseService;
import com.example.cms.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public CourseDto create(CourseDto dto) {
        Course course = Mapper.toCourse(dto);
        Course saved = courseRepository.save(course);
        return Mapper.toCourseDto(saved);
    }

    @Override
    public List<CourseDto> getAll() {
        return courseRepository.findAll().stream()
                .map(Mapper::toCourseDto).toList();
    }
}
