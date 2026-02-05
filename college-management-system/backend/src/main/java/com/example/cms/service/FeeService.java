package com.example.cms.service;

import com.example.cms.dto.FeeDto;

public interface FeeService {
    FeeDto createOrUpdate(FeeDto dto);
    FeeDto getByStudentId(Long studentId);
}
