package com.springboot_rest_curd_employee_with_spring_data_jpa.demo.dao;

import com.springboot_rest_curd_employee_with_spring_data_jpa.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}


