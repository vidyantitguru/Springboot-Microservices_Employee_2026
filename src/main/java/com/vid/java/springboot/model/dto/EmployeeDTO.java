package com.vid.java.springboot.model.dto;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
public class EmployeeDTO
{
    private Long id;
    private String empName;
    private String empEmail;
    private String empCode;
    private String companyName;
}
