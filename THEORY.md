## Equals and hashCode contracts.

### 1. Introduction

#### How we compare objects

In Java, objects aren't just data; each has its own address in memory. The == operator answers the question "Are these the same box?", meaning it compares references (addresses), not contents. The equals method is designed to compare contents. By default, unless overridden, equals behaves like ==.

```java
Person p1 = new Person("Greg", 20);
Person p2 = new Person("Greg", 20);

System.out.println(p1 == p2); // false — these are different objects in memory!
```

To consider two different objects data-equal (for example, if all significant fields match), you must override equals. And if you plan to use objects in hash collections, be sure to correctly override hashCode as well.

```java
class Person {
    String name;
    int age;
    
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // these are the same object
        if (o == null || getClass() != o.getClass()) return false; // check the class
        Person person = (Person) o; // cast to the correct type
        return age == person.age && name.equals(person.name); // compare fields
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age); // to work with HashSet/HashMap
    }
}
```

🟢 Using **HashSet**

```java
Set<Person> set = new HashSet<>();

set.add(new Person("Greg", 20));
set.add(new Person("Greg", 20));

System.out.println(set.size()); //1
```

If we hadn't overridden the `hashCode()` method, we would have gotten **2**!

- **More details**

**🧠 How HashSet actually works**

1. First, it searches by `hashCode()`
2. Then it checks `equals()`

---

**❗ if the hashCode is different:**

👉 the objects aren't even compared using equals

👉 they're immediately considered different (even though they actually have the same set of parameters)

🔷 What does `Objects.hash(name, age)` mean

👉 means:

> "make a single number (hash) from all these fields"
>

**If the hashCode is the same:**

👉 Java checks equals

**If different:**

👉 doesn't even compare further

**🧠 Important: this is NOT the object's data**

Default `hashCode()`:

- ❌ doesn't look at the fields (`name`, `age`)
- ❌ does not compare contents
- ✔ uses the object itself as a "unique entity in memory"

**📌 Simplified:**

```
new Person("Greg", 20) → hashCode = 12345678
new Person("Greg", 20) → hashCode = 87654321
```

Even though the data is the same, the codes are different.

This override is critical for working correctly with HashSet/HashMap: without equals and hashCode, collections will consider even objects with identical data to be different.

The equivalence relation in equals depends on your requirements: you can compare across all fields or across some fields (for example, only the email address for User) – consistency and contract compliance are important.

#### Where is this especially important?

- In hash table-based collections: HashSet, HashMap, LinkedHashSet, etc.
- When searching and deleting elements in collections: without a correct equals, the desired object may not be found.
- In business logic: for example, two Users with the same email address should be considered the same user.

#### hashCode — why is it needed?

Hash collections (e.g., HashSet, HashMap) use hash tables. The hashCode method calculates an integer — the "bucket address" where the object will be placed. If two objects are equal, their hashCode must match. Violate this rule, and the collections will behave unpredictably.

### 2. The equals and hashCode Contract

#### The equals Contract

Basic requirements for equals behavior:

- **Reflexivity:** a.equals(a) is always true.
- **Symmetry:** if a.equals(b) is true, then b.equals(a) is also true.
- **Transitivity:** if a.equals(b) and b.equals(c), then a.equals(c) is also true.
- **Consistency:** if objects are immutable, the result of calls is stable.
- **Comparison with null:** no object is null.

#### The hashCode Contract

- If two objects are equal, their hashCodes are equal.
- If the objects are not equal, their hashCodes may match (collisions are allowed, but undesirable).
- As long as an object doesn't logically change, its hashCode must remain constant.

In other words, a matching hashCode is a necessary, but not sufficient, condition for equality: the same hash does not guarantee equality according to equals.

### 3. Implementing equals and hashCode: An Example

Consider the Person class, where equality is determined by the name and age fields.

```java
public class Person {
    private String name;
    private int age;
    
    // Constructor, getters, setters...
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Compare references
        if (o == null || getClass() != o.getClass()) return false; // Check class
        
        Person person = (Person) o; // Type cast
        
        // Compare fields
        return age == person.age &&
        (name != null ? name.equals(person.name) : person.name == null);
    }
    
    @Override
    public int hashCode() {
        int result = name != null ? name.hashCode() : 0;
        result = 31 * result + age; // 31 is a common choice of prime number
        return result;
    }
}
```

- First, quick checks: reference and class.
- Then, compare the significant fields.
- HashCode uses the prime number 31 to reduce collisions.

#### Using Objects.equals and Objects.hash

Starting with Java 7, the Objects class simplifies code and makes it null-safe:

```java
import java.util.Objects;

@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Person person = (Person) o;
    return age == person.age &&
    Objects.equals(name, person.name);
}

@Override
public int hashCode() {
    return Objects.hash(name, age);
}
```

### 4. equals, hashCode, and compareTo: how are they related?

#### How are equals and compareTo related?

The Comparable interface defines a compareTo method that returns a negative/zero/positive number for "less than/equal to/greater than." Ideally, a.compareTo(b) == 0 implies a.equals(b). The converse is not required.

If consistency is violated (for example, compareTo compares only by age, while equals compares by name and age), sortable collections like TreeSet/TreeMap may behave unexpectedly: objects are considered "equal" in terms of order, but not equal in content.

#### equals and hashCode in collections

- In HashSet and HashMap, add/search/remove operations rely on the correct implementation of equals and hashCode.
- Without overriding, these collections consider objects "different" even if their data is the same.

### 5. Examples: How it works in collections

#### HashSet: Storing Unique Objects

```java
Set<Person> people = new HashSet<>();
    people.add(new Person("Greg", 20));
    people.add(new Person("Greg", 20)); // Duplicate

    System.out.println(people.size()); // 1, if equals/hashCode are implemented correctly
```

Without a correct equals/hashCode, both objects will be included in the set.

#### HashMap: Search by Key

```java
Map<Person, String> map = new HashMap<>();
    Person p1 = new Person("Hana", 25);
    Person p2 = new Person("Hana", 25);

    map.put(p1, "User 1");
    System.out.println(map.get(p2)); // "User 1", if equals/hashCode are implemented correctly
```

Without a contract, the collection will return null—for it, these are "different" keys.

### 6. Best Practices: Implementation Tips

- Include all fields that define the "identity" of an object in equals/hashCode. - Avoid using mutable fields (those that change after being added to a collection) when calculating hashCode.
- Delegate method generation to your IDE—there's less chance of typos.
- In equals, first check this == o, then the class, then the fields.
- Use Objects.equals to compare object fields.
- For hashcode, use Objects.hash or the proven pattern with a multiplier of 31.

### 7. Useful nuances

#### Why can't you just use hashCode?

Collisions are inevitable: different objects can have the same hashCode. A hash is just a quick reference for a bucket; equals makes the final decision about equality.

#### Is it possible to avoid overriding equals and hashCode?

Only if you are sure that objects will never be compared by content and will not become keys/unique elements in collections. In practice, this is rare.

#### The difference between ==, equals, and compareTo

| **Operator/Method** | **What does it compare?** | **What is it used for?** |
| --- | --- | --- |
| `==` | References (memory addresses) | "Is this the same object?" check |
| `equals` | Object contents | Equality based on business logic |
| `compareTo` | Order (less than/equal to/greater than) | Sorting, ordering |

### 8. Common mistakes in implementing equals and hashCode

**Error №1: Overriding equals but forgetting hashCode.** Objects are considered equal, but end up in different hash table buckets—searching and deleting breaks.

**Error №2: Using mutable fields in hashCode.** If a field changes after being added to the collection, the object is "lost": the hash changes, but the bucket does not.

**Error №3: Symmetry/transitivity of equals is broken.** a.equals(b) evaluates to true, but b.equals(a) evaluates to false, or transitivity is broken—collections begin to behave unpredictably.

**Error №4: Not checking the class in equals.** Comparing objects of different classes produces incorrect results or exceptions.

**Error №5: Comparing strings and objects using ==. The == operator compares references; use equals for content.

**Error №6: Inconsistent compareTo and equals.** If a.compareTo(b) == 0 but !a.equals(b), TreeSet/TreeMap collections may consider elements equal for ordering but different for equality—this is a source of "ghosts" and duplicates.
