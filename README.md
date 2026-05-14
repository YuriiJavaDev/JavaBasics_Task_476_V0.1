# HR System: Object Identity in HashMaps (JavaBasics_Task_476_V0.1)

## 📖 Description
In professional software development, objects are often used as keys in a `Map`. This project explores the **Contract between equals() and hashCode()** specifically for `HashMap` performance. We simulate an HR system where employees are identified by a combination of their name and a unique ID. By correctly overriding the identity methods, we ensure that the system can retrieve an employee's role using any instance of an `Employee` object that carries the correct credentials, regardless of its location in memory.

## 📋 Requirements Compliance
- **Dual-Field Identity**: Linked both `employeeName` and `employeeId` in `equals()` and `hashCode()` to ensure unique identification.
- **HashMap Interoperability**: Demonstrated that `Map.get()` successfully retrieves values when provided with a logically equivalent but separate key instance.
- **Data Integrity**: Ensured that the internal state of the `Employee` class remains protected and used consistently for hashing.

## 🚀 Architectural Stack
- Java 8+ (Collections Framework, HashMap)

## 🏗️ Implementation Details
- **Employee**: The model class serving as a complex key for the HR system.
- **HrSystemApp**: The execution class demonstrating successful value retrieval from the Map.

## 📋 Expected result
```text
Retrieved Role: Employee
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_476/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── HrSystemApp.java
    │                 └── hr/
    │                     └── models/
    │                         └── Employee.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.hr.models.Employee;
import java.util.HashMap;
import java.util.Map;

public class HrSystemApp {

    public static void main(String[] args) {

        Employee first = new Employee("Alice", 123);
        Employee second = new Employee("Alice", 123);

        Map<Employee, String> roles = new HashMap<>();

        roles.put(first, "Employee");

        String retrievedRole = roles.get(second);
        System.out.println("Retrieved Role: " + retrievedRole);
    }
}
```
```java
package com.yurii.pavlenko.hr.models;

import java.util.Objects;

public class Employee {
    private final String employeeName;
    private final int employeeId;

    public Employee(String employeeName, int employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return employeeId == employee.employeeId &&
                Objects.equals(employeeName, employee.employeeName);
    }

    @Override
    public int hashCode() {
         return Objects.hash(employeeName, employeeId);
    }

    @Override
    public String toString() {
        return "Employee: " + employeeName + " (ID: " + employeeId + ")";
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
