package com.example.DepartmentManagementApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Department {

    @Id
    private Integer id;
    private String name;
    private String manager;
    private String location;
    private int employeeCount;
    private double budget;

    public Department() {}

    // getters & setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getManager() { return manager; }
    public void setManager(String manager) { this.manager = manager; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(int employeeCount) { this.employeeCount = employeeCount; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
}
