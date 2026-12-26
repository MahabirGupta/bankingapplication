package com.mahabir.bankingapplication;

public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(Long id){
        super("Employee not found with ID:  "+id);
    }

}
