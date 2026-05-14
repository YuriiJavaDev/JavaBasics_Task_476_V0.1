package com.yurii.pavlenko.hr.models;

import java.util.Objects;

/**
 * Represents an employee. Objects of this class can be used as keys in HashMaps
 * due to the overridden equals and hashCode methods.
 */
public class Employee {
    private final String employeeName;
    private final int employeeId;

    public Employee(String employeeName, int employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    @Override
    public boolean equals(Object o) {
        // Check for reference equality
        if (this == o) return true;
        // Check for null and class compatibility
        if (o == null || getClass() != o.getClass()) return false;
        // Compare internal fields
        Employee employee = (Employee) o;
        return employeeId == employee.employeeId &&
                Objects.equals(employeeName, employee.employeeName);
    }

    @Override
    public int hashCode() {
        // Hash must be generated using the same fields as equals
        return Objects.hash(employeeName, employeeId);
    }

    @Override
    public String toString() {
        return "Employee: " + employeeName + " (ID: " + employeeId + ")";
    }
}