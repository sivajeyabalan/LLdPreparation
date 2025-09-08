package com.employee.services;

import com.employee.models.Employee;
import com.employee.models.Department;
import com.employee.repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;

public class EmployeeService {
    private EmployeeRepository employeeRepository;
    
    public EmployeeService() {
        this.employeeRepository = new EmployeeRepository();
    }
    
    public boolean addEmployee(Employee employee) {
        return employeeRepository.saveEmployee(employee);
    }
    
    public boolean updateEmployee(Employee employee) {
        return employeeRepository.updateEmployee(employee);
    }
    
    public boolean deleteEmployee(String employeeId) {
        return employeeRepository.deleteEmployee(employeeId);
    }
    
    public Employee getEmployee(String employeeId) {
        return employeeRepository.findEmployeeById(employeeId).orElse(null);
    }
    
    public List<Employee> getAllEmployees() {
        return employeeRepository.getAllEmployees();
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.getEmployeesByDepartment(department);
    }
    
    public boolean addDepartment(Department department) {
        return employeeRepository.saveDepartment(department);
    }
    
    public List<Department> getAllDepartments() {
        return employeeRepository.getAllDepartments();
    }
    
    public Double calculateSalary(String employeeId) {
        Optional<Employee> employee = employeeRepository.findEmployeeById(employeeId);
        if (employee.isPresent()) {
            return employee.get().getSalary();
        }
        return null;
    }
    
    public boolean promoteEmployee(String employeeId, String newPosition, double newSalary) {
        Optional<Employee> employee = employeeRepository.findEmployeeById(employeeId);
        if (employee.isPresent()) {
            Employee emp = employee.get();
            emp.setPosition(newPosition);
            emp.setSalary(newSalary);
            return employeeRepository.updateEmployee(emp);
        }
        return false;
    }
    
    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepository.searchEmployeesByName(name);
    }
}
