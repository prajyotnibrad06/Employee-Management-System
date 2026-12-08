import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Employee {
    String id;
    String name;
    int age;
    String department;
    double salary;

    Employee(String id, String name, int age,
             String department, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("------------------------------");
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Department : " + department);
        System.out.println("Salary     : " + salary);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Map<String, Employee> employees = new HashMap<>();

    // Read non-empty text
    static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    // Read valid integer
    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                if (value > 0) return value;

                System.out.println("Enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }
    static int readMenuChoice() {
    while (true) {
        try {
            System.out.print("Enter your choice: ");
            int value = Integer.parseInt(sc.nextLine());

            if (value >= 0) return value;

            System.out.println("Enter a valid menu option.");
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid integer.");
        }
    }
}

    // Read valid salary
    static double readSalary(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println("Enter a valid salary.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    // Add employee
    static void addEmployee() {
        System.out.println("\n--- Add Employee ---");

        String id = readText("Enter Employee ID: ");

        if (employees.containsKey(id)) {
            System.out.println("Employee ID already exists.");
            return;
        }

        String name = readText("Enter Name: ");
        int age = readInt("Enter Age: ");
        String department = readText("Enter Department: ");
        double salary = readSalary("Enter Salary: ");

        Employee emp = new Employee(
            id, name, age, department, salary
        );

        employees.put(id, emp);

        System.out.println("Employee added successfully!");
    }

    // Update employee
    static void updateEmployee() {
        System.out.println("\n--- Update Employee ---");

        String id = readText("Enter Employee ID: ");
        Employee emp = employees.get(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        emp.name = readText("Enter New Name: ");
        emp.age = readInt("Enter New Age: ");
        emp.department = readText("Enter New Department: ");
        emp.salary = readSalary("Enter New Salary: ");

        System.out.println("Employee updated successfully!");
    }

    // Delete employee
    static void deleteEmployee() {
        System.out.println("\n--- Delete Employee ---");

        String id = readText("Enter Employee ID: ");

        if (employees.remove(id) != null) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    // Search employee
    static void searchEmployee() {
        System.out.println("\n--- Search Employee ---");

        String id = readText("Enter Employee ID: ");
        Employee emp = employees.get(id);

        if (emp != null) {
            emp.display();
        } else {
            System.out.println("Employee not found.");
        }
    }

    // Display all employees
   static void listEmployees() {
    if (employees.isEmpty()) {
        System.out.println("No employees found.");
        return;
    }

    for (Employee emp : employees.values()) {
        emp.display();
    }
}

static void highestSalary() {
    if (employees.isEmpty()) {
        System.out.println("No employees found.");
        return;
    }

    Employee highest = null;

    for (Employee emp : employees.values()) {
        if (highest == null || emp.salary > highest.salary) {
            highest = emp;
        }
    }

    System.out.println("Employee with Highest Salary:");
    highest.display();
}
    // Calculate average salary
    static void averageSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        double total = 0;

        for (Employee emp : employees.values()) {
            total += emp.salary;
        }

        double average = total / employees.size();

        System.out.printf("Average Salary: %.2f%n", average);
    }

    // Filter employees by department
    static void filterDepartment() {
        System.out.println("\n--- Department Filter ---");

        String department = readText("Enter Department: ");
        boolean found = false;

        for (Employee emp : employees.values()) {
            if (emp.department.equalsIgnoreCase(department)) {
                emp.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }

    // Main menu
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. List All Employees");
            System.out.println("6. Highest Salary");
            System.out.println("7. Average Salary");
            System.out.println("8. Filter by Department");
            System.out.println("0. Exit");
            System.out.println("================================");

           choice = readMenuChoice();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    updateEmployee();
                    break;
                case 3:
                    deleteEmployee();
                    break;
                case 4:
                    searchEmployee();
                    break;
                case 5:
                    listEmployees();
                    break;
                case 6:
                    highestSalary();
                    break;
                case 7:
                    averageSalary();
                    break;
                case 8:
                    filterDepartment();
                    break;
                case 0:
                    System.out.println("Thank you for using the application!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}

