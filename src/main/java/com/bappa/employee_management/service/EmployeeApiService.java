package com.bappa.employee_management.service;

import com.bappa.employee_management.exception.EmployeeNotFoundException;
import com.bappa.employee_management.model.EmployeeApi;
import com.bappa.employee_management.repository.EmployeeApiRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeApiService {
    private final EmployeeApiRepository employeeApiRepository;

    public EmployeeApiService(EmployeeApiRepository employeeApiRepository) {
        this.employeeApiRepository = employeeApiRepository;
    }
    // Get all employees
    public List<EmployeeApi> getAllEmployees(){
        return employeeApiRepository.findAll();
    }
    // Get employee by ID
    public Optional<EmployeeApi> getEmployeeById(Long id) {
        //return employeeApiRepository.findById(id)
        return Optional.of(employeeApiRepository.findById(id))
                .orElseThrow(()-> new EmployeeNotFoundException(
                        HttpStatus.NOT_FOUND, "Employee not found with id: " + id
                ));
    }
    // Add employee
    public EmployeeApi saveEmployee(EmployeeApi employeeApi) {
        return employeeApiRepository.save(employeeApi);
    }

    public EmployeeApi updateEmployee(Long id, EmployeeApi employeeApi) {
        EmployeeApi existingEmployee = employeeApiRepository.findById(id)
                .orElseThrow(()->
                        new EmployeeNotFoundException(HttpStatus.NOT_FOUND, "Employee not found with: " +id));
        existingEmployee.setName(employeeApi.getName());
        existingEmployee.setEmail(employeeApi.getEmail());
        existingEmployee.setDepartment(employeeApi.getDepartment());
        existingEmployee.setSalary(employeeApi.getSalary());

        return employeeApiRepository.save(existingEmployee);
    }

    // Delete employee
    public void deleteEmployeeById(Long id) {
        if(!employeeApiRepository.existsById(id)){
            //throw new RuntimeException("Employee not found with id : " + id);
            throw new EmployeeNotFoundException(HttpStatus.NOT_FOUND, "Employee not found with id : " + id);
        }
        employeeApiRepository.deleteById(id);
    }
}
