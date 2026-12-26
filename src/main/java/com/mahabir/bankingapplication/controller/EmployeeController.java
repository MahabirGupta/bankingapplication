package com.mahabir.bankingapplication.controller;

import com.mahabir.bankingapplication.entity.Employee;
import com.mahabir.bankingapplication.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("create")
    public ResponseEntity<Void> createEmployee(@Valid @RequestBody Employee employee) {
        employeeService.createEmployee(employee);
      return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("get/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id){

       return ResponseEntity.ok(employeeService.getEmployeeById(id));

    }
}
