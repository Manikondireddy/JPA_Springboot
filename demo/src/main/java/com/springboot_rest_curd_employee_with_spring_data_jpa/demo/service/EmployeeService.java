
package com.springboot_rest_curd_employee_with_spring_data_jpa.demo.service;

import com.springboot_rest_curd_employee_with_spring_data_jpa.demo.entity.Employee;
import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int id);

    Employee save(Employee employee);

    void deleteById(int id);
}
