import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class EmployeeManagement {

    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Employee Management ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Remove Employee");
            System.out.println("4. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    list.add(new Employee(id, name));
                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Employees List ---");
                    if (list.isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        for (Employee e : list) {
                            System.out.println(e.id + " - " + e.name);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Remove: ");
                    int removeId = sc.nextInt();

                    boolean found = false;
                    for (Employee e : list) {
                        if (e.id == removeId) {
                            list.remove(e);
                            found = true;
                            System.out.println("Employee Removed!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
