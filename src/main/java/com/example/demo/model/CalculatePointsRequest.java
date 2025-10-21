package com.example.demo.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CalculatePointsRequest {
    // TODO task 2.2 add validation
    // TODO task 2.3 write API documentaition for request
    private BigDecimal amount;
    private String type;
    private LocalDate date;
}
