// LambdaAndStreamOperations.java
import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + "%)";
    }
}

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " (" + category + ", ₹" + price + ")";
    }
}

public class LambdaAndStreamOperations {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Lambda & Stream Operations Menu =====");
            System.out.println("1. Sort Employees (Lambda Expressions)");
            System.out.println("2. Filter & Sort Students (Stream API)");
            System.out.println("3. Product Stream Operations (Grouping, Max, Avg)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> sortEmployees();
                case 2 -> filterAndSortStudents();
                case 3 -> productStreamOperations();
                case 4 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    // ---------- PART A ----------
    private static void sortEmployees() {
        List<Employee> employees = Arrays.asList(
            new Employee("Riya", 25, 55000),
            new Employee("Aman", 30, 70000),
            new Employee("Sneha", 22, 48000),
            new Employee("Karan", 28, 62000)
        );

        System.out.println("\nOriginal Employee List:");
        employees.forEach(System.out::println);

        // Sort by name
        employees.sort((e1, e2) -> e1.name.compareToIgnoreCase(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);

        // Sort by age
        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        System.out.println("\nSorted by Age:");
        employees.forEach(System.out::println);

        // Sort by salary (descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\nSorted by Salary (Descending):");
        employees.forEach(System.out::println);
    }

    // ---------- PART B ----------
    private static void filterAndSortStudents() {
        List<Student> students = Arrays.asList(
            new Student("Riya", 85),
            new Student("Aman", 72),
            new Student("Sneha", 91),
            new Student("Karan", 68),
            new Student("Meena", 79)
        );

        System.out.println("\nStudents scoring above 75%, sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name + " (" + s.marks + "%)")
                .forEach(System.out::println);
    }

    // ---------- PART C ----------
    private static void productStreamOperations() {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Smartphone", 40000, "Electronics"),
            new Product("Shirt", 1500, "Clothing"),
            new Product("Jeans", 2500, "Clothing"),
            new Product("Mixer", 3500, "Home Appliances"),
            new Product("Vacuum Cleaner", 5000, "Home Appliances")
        );

        // Group by category
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("\nProducts Grouped by Category:");
        grouped.forEach((cat, list) -> System.out.println(cat + " -> " + list));

        // Find most expensive product in each category
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));

        System.out.println("\nMost Expensive Product in Each Category:");
        maxByCategory.forEach((cat, prod) ->
                System.out.println(cat + " -> " + prod.get().name + " (₹" + prod.get().price + ")")
        );

        // Calculate average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));

        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
