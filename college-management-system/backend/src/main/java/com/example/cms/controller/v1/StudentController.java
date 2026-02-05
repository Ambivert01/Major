package com.example.cms.controller.v1;

import com.example.cms.dto.StudentDto;
import com.example.cms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDto> create(@RequestBody StudentDto dto) {
        return ResponseEntity.ok(studentService.create(dto));
    }

    @GetMapping("/roll/{rollNumber}")
    public ResponseEntity<StudentDto> getByRollNumber(@PathVariable String rollNumber) {
        return ResponseEntity.ok(studentService.getByRollNumber(rollNumber));
    }

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAll() {
        return ResponseEntity.ok(studentService.getAll());
    }
}
