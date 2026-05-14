### You are the architect of a new, high-performance HR system, and one of your key tasks is to accurately manage employee records. In this system, each employee is uniquely identified not only by their name, but also by a combination of their name and a unique identification number.

#### - Start by designing the Employee class. This class should encapsulate two key pieces of information: employeeName (a string value) and employeeId (an integer). The goal is for your system to recognize two Employee objects as representing the same person if their employeeName and employeeId values ​​are identical. To achieve this, you must carefully override the equals and hashCode methods within your Employee class, making them depend on both fields.

#### - Now let's test the intelligence of your system: create two completely separate Employee objects in memory. Assign both objects the same employeeName and employeeId values—for example, both could be "Alice" with the ID 123. Then set up a HashMap where the Employee objects serve as keys and the string values ​​represent, say, their assigned role. Using your first created Employee object, add a pair to this HashMap, associating it with the value "Employee."

#### - The moment of truth comes when you try to retrieve the information. Use your second created Employee object (the one that differs in memory but is logically identical) to attempt to retrieve the associated role from your HashMap. Display the retrieved role on the screen. If your equals and hashCode implementations are flawless, your system should triumphantly output "Employee," proving its ability to recognize the same employee regardless of the object instance used.

```java

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HrSystemApp {
    public static void main(String[] args) {
        // Create two independent objects with the same field values
        Employee first = new Employee("Alice", 123);
        Employee second = new Employee("Alice", 123);

        // A HashMap where the key is the Employee and the value is the role
        Map<Employee, String> roles = new HashMap<>();

        // Put the pair (key - first object, value - "Employee") into the map
        roles.put(first, "Employee");

        // Trying to get a value by a "logically equal" key (the second object)
        // This will only work if the equals and hashCode parameters are correct
        String role = roles.get(second);

        // Expected output: "Employee"
        System.out.println(role);
    }
}
```
