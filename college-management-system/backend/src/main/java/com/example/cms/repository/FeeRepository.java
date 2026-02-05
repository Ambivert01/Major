package com.example.cms.repository;

import com.example.cms.entity.Fee;
import com.example.cms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeeRepository extends JpaRepository<Fee, Long> {
    Optional<Fee> findByStudent(Student student);
}
