package crudoperations;

import java.util.Scanner;

public class EmployeeApp {
	public static void main(String[] args) {
        EmployeeCRUD dao = new EmployeeCRUD();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Database Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter salary: ");
                    double sal = sc.nextDouble();
                    dao.addEmployee(name, dept, sal);
                    break;

                case 2:
                    dao.viewEmployees();
                    break;

                case 3:
                    System.out.print("Enter employee ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new department: ");
                    String newDept = sc.nextLine();
                    System.out.print("Enter new salary: ");
                    double newSal = sc.nextDouble();
                    dao.updateEmployee(uid, newDept, newSal);
                    break;

                case 4:
                    System.out.print("Enter employee ID to delete: ");
                    int did = sc.nextInt();
                    dao.deleteEmployee(did);
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("⚠ Invalid choice, try again.");
            }
        }
    }

}
