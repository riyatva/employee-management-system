package com.riya.employee_management.service;

import com.riya.employee_management.entity.Employee;
import com.riya.employee_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {


    // Spring ne automatically object kar diya hai EmployeeRepository ka :
    private final EmployeeRepository employeeRepository;

    // Constructor :
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //Method likho :

    public Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }




}
