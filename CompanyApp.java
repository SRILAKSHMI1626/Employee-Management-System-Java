package EmployeeManagementSystem;

import java.util.*;

public class CompanyApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Developer");
        System.out.println("2. Manager");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Employee ID: ");
        int empID = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        Employee emp = null;

        if (choice == 1) {

            sc.nextLine();

            System.out.print("Enter Programming Language: ");
            String language = sc.nextLine();

            emp = new Developer(empID, name, salary, language);
        }

        else if (choice == 2) {

            System.out.print("Enter Team Size: ");
            int teamSize = sc.nextInt();

            emp = new Manager(empID, name, salary, teamSize);
        }

        else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        System.out.println("\n------ Employee Details ------");

        emp.displayDetails();

        Bonus n = (Bonus) emp;

        System.out.println("Employee Bonus: " + n.calculateBonus());

        sc.close();
    }
}