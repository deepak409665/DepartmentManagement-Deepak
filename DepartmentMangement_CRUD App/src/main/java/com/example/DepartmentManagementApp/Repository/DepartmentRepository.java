package com.example.DepartmentManagementApp.Repository;

import com.example.DepartmentManagementApp.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
