package com.unchk.service;

import com.unchk.models.Employee;
import com.unchk.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(
            EmployeeRepository employeeRepository
    ) {

        this.employeeRepository =
                employeeRepository;

    }

    public List<Employee> getAll() {

        return employeeRepository.findAll();

    }

    public Employee create(
            Employee employee
    ) {

        return employeeRepository.save(
                employee
        );

    }

    public Employee update(

            Long id,

            Employee employee

    ) {

        Employee existing =
                employeeRepository
                        .findById(id)
                        .orElseThrow();

        existing.setFirstname(
                employee.getFirstname()
        );

        existing.setLastname(
                employee.getLastname()
        );

        existing.setEmail(
                employee.getEmail()
        );

        existing.setPhone(
                employee.getPhone()
        );

        existing.setPosition(
                employee.getPosition()
        );

        existing.setDepartment(
                employee.getDepartment()
        );

        existing.setHireDate(
                employee.getHireDate()
        );

        existing.setPersonnelType(
                employee.getPersonnelType()
        );

        existing.setMatricule(
                employee.getMatricule()
        );

        return employeeRepository.save(
                existing
        );

    }

    public void delete(
            Long id
    ) {

        employeeRepository.deleteById(
                id
        );

    }

}