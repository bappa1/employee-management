package com.bappa.employee_management.controller;

import com.bappa.employee_management.exception.EmployeeNotFoundException;
import com.bappa.employee_management.model.EmployeeApi;
import com.bappa.employee_management.service.EmployeeApiService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeApiController {
    private final EmployeeApiService employeeApiService;

    public EmployeeApiController(EmployeeApiService employeeApiService) {
        this.employeeApiService = employeeApiService;
    }
    // GET - Retrieve all employees
    @GetMapping
    public ResponseEntity<List<EmployeeApi>> getAllEmployees() {
        List<EmployeeApi> employees = employeeApiService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    // GET - Retrieve employee by ID
    /*@GetMapping("/{id}")
    public ResponseEntity<EmployeeApi> getEmployeeById(@PathVariable Long id) {
        return employeeApiService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeApi> getEmployeeById(@PathVariable Long id) {
        EmployeeApi employee = employeeApiService.getEmployeeById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        HttpStatus.NOT_FOUND, "Employee not found with id: " + id));
        return ResponseEntity.ok(employee);
    }
    // POST - Add employee
    @PostMapping
    public ResponseEntity<EmployeeApi> addEmployee(@Valid @RequestBody EmployeeApi employeeApi) {
        EmployeeApi saveEmployee = employeeApiService.saveEmployee(employeeApi);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saveEmployee);
    }

    // PUT - Update employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeApi> updateEmployee(@PathVariable Long id, @RequestBody EmployeeApi employeeApi) {
        EmployeeApi updateEmployee = employeeApiService.updateEmployee(id, employeeApi);
        return ResponseEntity.ok(updateEmployee);
    }

    // DELETE - Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id) {
        employeeApiService.deleteEmployeeById(id);
        return ResponseEntity.noContent().build();
    }
}
