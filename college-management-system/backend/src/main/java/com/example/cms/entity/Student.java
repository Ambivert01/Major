package com.example.cms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Student {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String rollNumber;

    @Column(nullable = false)
    private String name;

    // simple marks structure for demo: internal + external total
    private Integer internalMarks;
    private Integer externalMarks;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}
