package com.example.EmployeeDemo;


/**
 * Hello world!
 *
 */

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Enter Details");
            System.out.println("2. Find Student By ID");
            System.out.println("3. Find All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Employee p1 = new Employee();

                    System.out.print("Enter Employee Id: ");
                    p1.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    p1.setName(sc.nextLine());

          
                    
                    System.out.print("Enter Employee Dept: ");
                    p1.setDept(sc.nextLine());
                    
         
                    
                    System.out.print("Enter Employee Salary: ");
                    p1.setSalary(sc.nextInt());
                    
                    sc.nextLine();   
                    
                    System.out.print("Enter Employee Joining Date: ");
                    p1.setDate(sc.nextLine());
                    
                    dao.insert(p1);
                    System.out.println("Student Details entered Successfully");
                    break;

                case 2:
                    System.out.print("Enter Employee Id: ");
                    int id = sc.nextInt();

                    Employee product = dao.findById(id);

                    if (product != null) {
                        System.out.println(product);
                    } else {
                        System.out.println("Employee Not Found");
                    }
                    break;

                case 3:
                    List<Employee> products = dao.findAll();

                    for (Employee p : products) {
                        System.out.println(p);
                    }
                    break;

                case 4:
                    Employee p2 = new Employee();

                    System.out.print("Enter Employee Id: ");
                    p2.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter New Employee Name: ");
                    p2.setName(sc.nextLine());

                    System.out.print("Enter New Employee Dept: ");
                    p2.setDept(sc.nextLine());
                    
                    System.out.print("Enter New Employee Salary: ");
                    p2.setSalary(sc.nextInt());

                    System.out.print("Enter New Employee Date: ");
                    p2.setDate(sc.nextLine());
                    
                    dao.update(p2);
                    System.out.println("Emp Details Updated Successfully");
                    break;

                case 5:
                    System.out.print("Enter Emp Id: ");
                    int deleteId = sc.nextInt();

                    dao.delete(deleteId);
                    System.out.println("Empolyee Deleted Successfully");
                    break;

                case 6:
                    System.out.println("Exiting Application...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}


