package com.employee.repository;

import com.employee.models.Employee;
import com.employee.models.Department;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class EmployeeRepository {
    private Map<String, Employee> employees;
    private Map<String, Department> departments;
    
    public EmployeeRepository() {
        this.employees = new ConcurrentHashMap<>();
        this.departments = new ConcurrentHashMap<>();
    }
    
    public boolean saveEmployee(Employee employee) {
        try {
            employees.put(employee.getEmployeeId(), employee);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean updateEmployee(Employee employee) {
        if (employees.containsKey(employee.getEmployeeId())) {
            employees.put(employee.getEmployeeId(), employee);
            return true;
        }
        return false;
    }
    
    public boolean deleteEmployee(String employeeId) {
        Employee employee = employees.remove(employeeId);
        return employee != null;
    }
    
    public Optional<Employee> findEmployeeById(String employeeId) {
        return Optional.ofNullable(employees.get(employeeId));
    }
    
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        return employees.values().stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }
    
    public List<Employee> searchEmployeesByName(String name) {
        return employees.values().stream()
                .filter(emp -> emp.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public boolean saveDepartment(Department department) {
        try {
            departments.put(department.getDepartmentId(), department);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<Department> getAllDepartments() {
        return new ArrayList<>(departments.values());
    }
    
    public Optional<Department> findDepartmentById(String departmentId) {
        return Optional.ofNullable(departments.get(departmentId));
    }
    
    public boolean updateDepartment(Department department) {
        if (departments.containsKey(department.getDepartmentId())) {
            departments.put(department.getDepartmentId(), department);
            return true;
        }
        return false;
    }
}
