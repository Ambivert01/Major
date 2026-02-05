package com.example.cms.service.impl;

import com.example.cms.dto.FeeDto;
import com.example.cms.entity.Fee;
import com.example.cms.entity.Student;
import com.example.cms.exception.ResourceNotFoundException;
import com.example.cms.repository.FeeRepository;
import com.example.cms.repository.StudentRepository;
import com.example.cms.service.FeeService;
import com.example.cms.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeeServiceImpl implements FeeService {

    private final FeeRepository feeRepository;
    private final StudentRepository studentRepository;

    @Override
    public FeeDto createOrUpdate(FeeDto dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", dto.getStudentId()));

        Fee fee = feeRepository.findByStudent(student)
                .orElse(Fee.builder().student(student).build());

        fee.setTotalFee(dto.getTotalFee());
        fee.setPaidAmount(dto.getPaidAmount());
        fee.setBalanceAmount(dto.getBalanceAmount());

        Fee saved = feeRepository.save(fee);
        return Mapper.toFeeDto(saved);
    }

    @Override
    public FeeDto getByStudentId(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", studentId));
        Fee fee = feeRepository.findByStudent(student)
                .orElseThrow(() -> new ResourceNotFoundException("Fee", "studentId", studentId));
        return Mapper.toFeeDto(fee);
    }
}
