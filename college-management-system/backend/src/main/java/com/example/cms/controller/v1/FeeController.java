package com.example.cms.controller.v1;

import com.example.cms.dto.FeeDto;
import com.example.cms.service.FeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/fees")
@RequiredArgsConstructor
public class FeeController {

    private final FeeService feeService;

    @PostMapping
    public ResponseEntity<FeeDto> createOrUpdate(@RequestBody FeeDto dto) {
        return ResponseEntity.ok(feeService.createOrUpdate(dto));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<FeeDto> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(feeService.getByStudentId(studentId));
    }
}
