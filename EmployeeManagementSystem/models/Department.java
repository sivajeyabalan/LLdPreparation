package com.employee.models;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String departmentId;
    private String name;
    private String head;
    private String location;
    private List<String> employeeIds;
    
    public Department(String name, String head) {
        this.departmentId = generateDepartmentId();
        this.name = name;
        this.head = head;
        this.employeeIds = new ArrayList<>();
    }
    
    private String generateDepartmentId() {
        return "DEPT" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getHead() {
        return head;
    }
    
    public void setHead(String head) {
        this.head = head;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public List<String> getEmployeeIds() {
        return employeeIds;
    }
    
    public void setEmployeeIds(List<String> employeeIds) {
        this.employeeIds = employeeIds;
    }
    
    public void addEmployee(String employeeId) {
        if (!employeeIds.contains(employeeId)) {
            employeeIds.add(employeeId);
        }
    }
    
    public void removeEmployee(String employeeId) {
        employeeIds.remove(employeeId);
    }
    
    public int getEmployeeCount() {
        return employeeIds.size();
    }
    
    @Override
    public String toString() {
        return "Department{" +
                "departmentId='" + departmentId + '\'' +
                ", name='" + name + '\'' +
                ", head='" + head + '\'' +
                ", location='" + location + '\'' +
                ", employeeCount=" + getEmployeeCount() +
                '}';
    }
}
