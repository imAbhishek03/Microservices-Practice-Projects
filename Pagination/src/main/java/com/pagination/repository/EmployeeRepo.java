package com.pagination.repository;

import com.pagination.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    Page<Employee> findByName(String name, Pageable pageable);
}
