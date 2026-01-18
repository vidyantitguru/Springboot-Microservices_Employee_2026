package com.vid.java.springboot.service.impl;

import com.vid.java.springboot.exception.BadRequestException;
import com.vid.java.springboot.exception.ResourceNotFoundException;
import com.vid.java.springboot.model.dto.EmployeeDTO;
import com.vid.java.springboot.model.entity.Employee;
import com.vid.java.springboot.repository.EmployeeRepository;
import com.vid.java.springboot.service.EmployeeService;
import org.modelmapper.ModelMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Objects;

@Service
public class EmployeeServiceImp implements EmployeeService {


    @Autowired
    private final EmployeeRepository employeeRepository;
    @Autowired
    private final ModelMapper modelMapper;


    public EmployeeServiceImp(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {
        if(employeeDTO.getId()!=null){
            throw new RuntimeException("Employee already exists");
        }
        Employee entity=modelMapper.map(employeeDTO, Employee.class);
        Employee saveEntity=employeeRepository.save(entity);
        return modelMapper.map(saveEntity,EmployeeDTO.class);
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
       /* if(id==null || employeeDTO.getId()==null){
            throw new RuntimeException("Please provide the user id");
        }*/
        if(id==null || employeeDTO.getId()==null){
            throw new BadRequestException("Please provide the user id");
        }
        if(!Objects.equals(id,employeeDTO.getId())){
            throw  new BadRequestException("Id mismatch");
        }
       /* employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));*/
        employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found with id:"+id));
        Employee entity=modelMapper.map(employeeDTO,Employee.class);
        Employee udateEmployee=employeeRepository.save(entity);
        return modelMapper.map(udateEmployee,EmployeeDTO.class);
    }

    @Override
    public void deleteEmployee(Long id) {
        /*Employee employee=employeeRepository.findById(id).
                orElseThrow(()->new RuntimeException("Employee not found"));*/
        Employee employee=employeeRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("Employee not found with id:"+id));
        employeeRepository.delete(employee);
    }

    @Override
    public EmployeeDTO getSingleEmployee(Long id) {
        Employee employee=employeeRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("Employee not found with id:" +id));
        return modelMapper.map(employee,EmployeeDTO.class);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employees=employeeRepository.findAll();
        if(employees.isEmpty()){
            throw new ResourceNotFoundException("No employees found");
        }
      return  employees.stream().map(emp->modelMapper.map(emp,EmployeeDTO.class)).toList();

    }

    @Override
    public EmployeeDTO getEmployeeByEmpCodeAndCompanyName(String empCode, String companyName) {
       Employee employee = employeeRepository.findByEmpCodeAndCompanyName(empCode,companyName)
               .orElseThrow(()->new ResourceNotFoundException("Employee not found with empCode:"+empCode+" and CompanyName"+ companyName));
       return modelMapper.map(employee,EmployeeDTO.class);
    }
}
