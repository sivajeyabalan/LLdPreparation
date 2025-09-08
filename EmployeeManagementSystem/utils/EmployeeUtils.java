package com.employee.utils;

import java.util.regex.Pattern;

public class EmployeeUtils {
    
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^\\+?[1-9]\\d{1,14}$");
    
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }
    
    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }
    
    public static String formatCurrency(double amount) {
        return String.format("$%.2f", amount);
    }
    
    public static String generateEmployeeId() {
        return "EMP" + System.currentTimeMillis();
    }
    
    public static String generateDepartmentId() {
        return "DEPT" + System.currentTimeMillis();
    }
    
    public static boolean isValidPosition(String position) {
        String[] validPositions = {
            "MANAGER", "DEVELOPER", "ANALYST", "DESIGNER", 
            "TESTER", "ADMIN", "HR", "ACCOUNTANT"
        };
        
        for (String validPosition : validPositions) {
            if (validPosition.equalsIgnoreCase(position)) {
                return true;
            }
        }
        return false;
    }
    
    public static double calculateTax(double salary) {
        if (salary <= 50000) {
            return salary * 0.1;
        } else if (salary <= 100000) {
            return 5000 + (salary - 50000) * 0.2;
        } else {
            return 15000 + (salary - 100000) * 0.3;
        }
    }
}
