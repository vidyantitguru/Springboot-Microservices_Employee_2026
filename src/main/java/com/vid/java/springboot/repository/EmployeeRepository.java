package com.vid.java.springboot.repository;

import com.vid.java.springboot.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

   Optional<Employee> findByEmpCodeAndCompanyName(String empName, String companyName);
}
