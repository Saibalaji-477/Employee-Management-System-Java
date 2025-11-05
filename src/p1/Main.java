package p1;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        // Load data when program starts
        service.loadFromFile();

        int choice;
        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1️⃣  Add Employee");
            System.out.println("2️⃣  View All Employees");
            System.out.println("3️⃣  Search Employee by ID");
            System.out.println("4️⃣  Delete Employee by ID");
            System.out.println("5️⃣  Update Employee by ID");
            System.out.println("6️⃣  Save & Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    service.addEmployee(new Employee(id, name, dept, salary));
                    break;

                case 2:
                    service.viewAll();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    service.searchById(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    service.deleteById(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine(); // consume newline
                    service.updateById(updateId, sc);
                    break;

                case 6:
                    service.saveToFile();
                    System.out.println("👋 Exiting... Bye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}
