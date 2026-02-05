// StudentDto.java
package com.example.cms.dto;

import lombok.Data;

@Data
public class StudentDto {
    private Long id;
    private String rollNumber;
    private String name;
    private Integer internalMarks;
    private Integer externalMarks;
    private Long courseId;
}
