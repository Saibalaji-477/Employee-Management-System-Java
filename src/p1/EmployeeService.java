package p1;
import java.io.*;
import java.util.*;
public class EmployeeService {
private List<Employee> employees=new ArrayList<Employee>();
	public void addEmployee(Employee e) {
		employees.add(e);
		System.out.println("✅ Employee added successfully!");
	}
	// 👀 View All
    public void viewAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            System.out.println("\nID | Name | Department | Salary");
            for (Employee e : employees) {
                System.out.println(e);
            }
        }
    }
	
    public void searchById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println("Found: " + e);
                return;
            }
        }
        System.out.println("❌ Employee not found!");
    }

    // 🗑️ Delete by ID
    public void deleteById(int id) {
        Iterator<Employee> it = employees.iterator();
        while (it.hasNext()) {
            Employee e = it.next();
            if (e.getId() == id) {
                it.remove();
                System.out.println("🗑️ Deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Employee not found!");
    }
 // ✏️ Update by ID
    public void updateById(int id, Scanner sc) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println("Editing Employee: " + e.getName());
                System.out.print("Enter new name (press Enter to skip): ");
                String newName = sc.nextLine();
                if (!newName.trim().isEmpty()) e.setName(newName);

                System.out.print("Enter new department (press Enter to skip): ");
                String newDept = sc.nextLine();
                if (!newDept.trim().isEmpty()) e.setDepartment(newDept);

                System.out.print("Enter new salary (press Enter to skip): ");
                String newSal = sc.nextLine();
                if (!newSal.trim().isEmpty()) {
                    try {
                        e.setSalary(Double.parseDouble(newSal));
                    } catch (Exception ex) {
                        System.out.println("Invalid salary format!");
                    }
                }

                System.out.println("✅ Employee details updated successfully!");
                System.out.print("Do you want to save changes to file (y/n)? ");
                String saveChoice = sc.nextLine();
                if (saveChoice.equalsIgnoreCase("y")) {
                    saveToFile();
                }
                return;
            }
        }
        System.out.println("❌ Employee ID not found!");
    }

    // 💾 Save to File
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter("employees.txt")) {
            for (Employee e : employees) {
                writer.println(e.getId() + "," + e.getName() + "," + e.getDepartment() + "," + e.getSalary());
            }
            System.out.println("💾 Data saved to file successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error saving file: " + e.getMessage());
        }
    }

    // 📂 Load from File
    public void loadFromFile() {
        employees.clear();
        try (Scanner sc = new Scanner(new File("employees.txt"))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String dept = parts[2];
                    double salary = Double.parseDouble(parts[3]);
                    employees.add(new Employee(id, name, dept, salary));
                }
            }
            System.out.println("📂 Data loaded from file successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("(No saved data found — starting fresh)");
        } catch (Exception e) {
            System.out.println("❌ Error loading file: " + e.getMessage());
        }
    }
	
}
