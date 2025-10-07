package com.pagination.controller;

import com.pagination.entity.Employee;
import com.pagination.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // localhost:8080/api/employees
    @GetMapping
    public ResponseEntity<?> findAllEmployee(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize
    ){
        List<Employee> employees = employeeService.findAllEmployee(pageNo, pageSize);

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/sort")
    public ResponseEntity<?> findAllEmployeeBySorted(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortDir
    ){
        List<Employee> employees = employeeService.findAllEmployeeBySorted(pageNo, pageSize, sortBy, sortDir);

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    @GetMapping("/filter")
    public ResponseEntity<?> findFilterredEmployees(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            @RequestParam(required = false, defaultValue = "id") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortDir,
            @RequestParam(required = false) String searchBy
    ){
        List<Employee> employees = employeeService.findFilterredEmployees(pageNo, pageSize, sortBy, sortDir, searchBy);

        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
}
