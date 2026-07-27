package com.bappa.employee_management.service;

import com.bappa.employee_management.exception.EmployeeNotFoundException;
import com.bappa.employee_management.model.Employee;
import com.bappa.employee_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    /*private final List<Employee> employeeList = new ArrayList<>();

    public EmployeeService(){
        Employee e1 = new Employee(1L, "Bappa", "IT", 50000);
        Employee e2 = new Employee(2L, "Aranya", "HR", 60000);
        Employee e3 = new Employee(3L, "Sudip", "Finance", 70000);
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);
    }

    public List<Employee> getAllEmployees(){
        *//*List<Employee> employeeList = new ArrayList<>();
        Employee e1 = new Employee(1L, "Bappa", "IT", 50000);
        Employee e2 = new Employee(2L, "Aranya", "HR", 60000);
        Employee e3 = new Employee(3L, "Sudip", "Finance", 70000);
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);*//*
        return employeeList;
    }*/

    /*public Employee getEmployeeById(Long id){
        *//*List<Employee> employeeList = new ArrayList<>();
        Employee e1 = new Employee(1L, "Bappa", "IT", 50000);
        Employee e2 = new Employee(2L, "Aranya", "HR", 60000);
        Employee e3 = new Employee(3L, "Sudip", "Finance", 70000);
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);*//*
        for(Employee employee:employeeList){
            if(employee.getId().equals(id)){
                return employee;
            }
        }
        //return null;
        //throw new RuntimeException("Employee not found with id: " + id);
        throw new EmployeeNotFoundException("Employee not found with id: " + id);
    }*/

    /*public Employee addEmployee(Employee employee){
        employeeList.add(employee);
        return employee;
    }

    public Employee updatedEmployee(Long id, Employee updateEmployee){
        for(Employee employee:employeeList){
            if(employee.getId().equals(id)){
                employee.setName(updateEmployee.getName());
                employee.setDepartment(updateEmployee.getDepartment());
                employee.setSalary(updateEmployee.getSalary());
                return employee;
            }
        }
        throw new EmployeeNotFoundException("Employee not found with id : " + id);
    }

    public void deleteEmployee(Long id){
        Employee employee = getEmployeeById(id);
        employeeList.remove(employee);
    }*/

    private final EmployeeRepository employeeRepository;


    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }
}
