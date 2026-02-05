// FeeDto.java
package com.example.cms.dto;

import lombok.Data;

@Data
public class FeeDto {
    private Long id;
    private Long studentId;
    private Double totalFee;
    private Double paidAmount;
    private Double balanceAmount;
}
