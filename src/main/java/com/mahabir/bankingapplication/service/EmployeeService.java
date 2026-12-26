package com.mahabir.bankingapplication.service;

import com.mahabir.bankingapplication.EmployeeNotFoundException;
import com.mahabir.bankingapplication.entity.Employee;
import com.mahabir.bankingapplication.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class EmployeeService {

    private static final Logger log= LoggerFactory.getLogger(EmployeeService.class);

    private EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void createEmployee(Employee employee) {
       employeeRepository.save(employee);
    }

    public Employee getEmployeeById(Long id) {
//        Employee employee=employeeRepository.findById(id).orElseThrow(()->new NoSuchElementException("Employee not found with ID:  "+id));
        Employee employee=employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException(id));
        log.info("Employee found with id:"+id);
        return employee;
    }
}
