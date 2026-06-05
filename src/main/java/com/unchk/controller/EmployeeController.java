package com.unchk.controller;

import com.unchk.models.Employee;
import com.unchk.service.EmployeeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(
            EmployeeService employeeService
    ) {

        this.employeeService =
                employeeService;

    }

    @GetMapping
    public List<Employee> getAll() {

        return employeeService.getAll();

    }

    @PostMapping
    public Employee create(

            @RequestBody
            Employee employee

    ) {

        return employeeService.create(
                employee
        );

    }

    @PutMapping("/{id}")
    public Employee update(

            @PathVariable
            Long id,

            @RequestBody
            Employee employee

    ) {

        return employeeService.update(
                id,
                employee
        );

    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id

    ) {

        employeeService.delete(
                id
        );

    }

}