package com.yurii.pavlenko.app;

import com.yurii.pavlenko.hr.models.Employee;
import java.util.HashMap;
import java.util.Map;

/**
 * Main application for testing the HR system's ability to recognize employees.
 */
public class HrSystemApp {

    public static void main(String[] args) {
        // Create two independent objects in memory with the same values
        Employee first = new Employee("Alice", 123);
        Employee second = new Employee("Alice", 123);

        // Map where the Employee object is the key
        Map<Employee, String> roles = new HashMap<>();

        // Association: the 'first' object is now a key for the "Employee" role
        roles.put(first, "Employee");

        // Attempting to retrieve the role using the 'second' object.
        // HashMap will use hashCode() to find the bucket and equals() to find the key.
        String retrievedRole = roles.get(second);

        // Success: the system recognizes 'second' as being identical to 'first'
        System.out.println("Retrieved Role: " + retrievedRole);
    }
}