package com.vid.java.springboot.controller;

import com.vid.java.springboot.exception.MissingParameterException;
import com.vid.java.springboot.model.dto.EmployeeDTO;
import com.vid.java.springboot.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/employees")

public class EmployeeController {

    @Autowired
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<EmployeeDTO> saveEmployee(@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO saveEmployeeDto=employeeService.saveEmployee(employeeDTO);
        return  new ResponseEntity<>(saveEmployeeDto, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long id){
        EmployeeDTO updateEmployeeDto= employeeService.updateEmployee(id,employeeDTO);
        return new ResponseEntity<>(updateEmployeeDto,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getSingleEmployee(@PathVariable Long id){
        EmployeeDTO getSingleEmployeeDto= employeeService.getSingleEmployee(id);
        return new ResponseEntity<>(getSingleEmployeeDto,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return  new ResponseEntity<>("Employee deleted Sucessfully", HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<Iterable<EmployeeDTO>> getAllEmployee(){
        Iterable<EmployeeDTO> getAllEmployeeDto= employeeService.getAllEmployees();
        return new ResponseEntity<>(getAllEmployeeDto,HttpStatus.OK);
    }

    @GetMapping("/get-by-empcode-and-company-name")
    public ResponseEntity<EmployeeDTO> getEmployeeByEmpCodeAndCompanyName(@RequestParam(required = false) String empCode,
                                                                          @RequestParam(required = false) String companyName) {
        List<String> missingParameter = new ArrayList<>();
        if (empCode == null || empCode.trim().isEmpty()) {
            missingParameter.add("empCode");
        }
        if(companyName==null || companyName.trim().isEmpty()){
            missingParameter.add("companyName");
        }

        if (!missingParameter.isEmpty()) {
            String finalMessage = missingParameter.stream().collect(Collectors.joining(","));
            throw new MissingParameterException("Please provide "+ finalMessage );
        }

      EmployeeDTO response = employeeService.getEmployeeByEmpCodeAndCompanyName(empCode,companyName);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
