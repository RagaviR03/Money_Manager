package com.project.dto;


import lombok.Data;
import java.time.LocalDate;

@Data
public class DateFilterRequest {

    private LocalDate startDate;
    private LocalDate endDate;
}
