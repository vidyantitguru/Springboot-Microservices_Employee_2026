package com.vid.java.springboot.service;

import com.vid.java.springboot.model.dto.EmployeeDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EmployeeService {

    EmployeeDTO saveEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO updateEmployee(Long id,EmployeeDTO employeeDTO);

    void deleteEmployee(Long id);

    EmployeeDTO getSingleEmployee(Long id);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeByEmpCodeAndCompanyName(String empCode, String companyName);
}
