package com.example.DepartmentManagementApp.Service;

import com.example.DepartmentManagementApp.Entity.Department;
import com.example.DepartmentManagementApp.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    public Department updateDepartment(Integer id, Department updatedDept) {
        Department existing = getDepartmentById(id);
        existing.setName(updatedDept.getName());
        existing.setManager(updatedDept.getManager());
        existing.setLocation(updatedDept.getLocation());
        existing.setEmployeeCount(updatedDept.getEmployeeCount());
        existing.setBudget(updatedDept.getBudget());
        return departmentRepository.save(existing);
    }

    public void deleteDepartment(Integer id) {
        Department dept = getDepartmentById(id);
        departmentRepository.delete(dept);
    }
}
