import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Department");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();
                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                employees.add(new Employee(id, name, dept, salary));
                System.out.println("Employee added successfully!");
            } else if (choice == 2) {
                if (employees.isEmpty()) {
                    System.out.println("No employees found.");
                } else {
                    for (Employee e : employees) {
                        System.out.println(e);
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                int id = sc.nextInt();
                boolean found = false;
                for (Employee e : employees) {
                    if (e.getId() == id) {
                        System.out.println(e);
                        found = true;
                    }
                }
                if (!found) System.out.println("Employee not found.");
            } else if (choice == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                boolean found = false;
                for (Employee e : employees) {
                    if (e.getId() == id) {
                        System.out.print("Enter New Department: ");
                        e.setDepartment(sc.nextLine());
                        System.out.println("Department updated successfully!");
                        found = true;
                    }
                }
                if (!found) System.out.println("Employee not found.");
            } else if (choice == 5) {
                System.out.println("Thank you!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}