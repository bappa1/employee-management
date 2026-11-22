package com.bappa.employee_management.repository;

import com.bappa.employee_management.model.EmployeeApi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeApiRepository extends JpaRepository<EmployeeApi, Long> {
}
