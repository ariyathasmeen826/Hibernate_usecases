package com.example.StudentDemo;

/**
 * Hello world!
 *
 */

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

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
                    Student p1 = new Student();

                    System.out.print("Enter Student Id: ");
                    p1.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    p1.setName(sc.nextLine());

          
                    
                    System.out.print("Enter Student Email: ");
                    p1.setEmail(sc.nextLine());
                    
         
                    
                    System.out.print("Enter Student Course: ");
                    p1.setCourse(sc.nextLine());
                    
   
                    System.out.print("Enter Student Age: ");
                    p1.setAge(sc.nextInt());
                    
                    dao.insert(p1);
                    System.out.println("Student Details entered Successfully");
                    break;

                case 2:
                    System.out.print("Enter Student Id: ");
                    int id = sc.nextInt();

                    Student product = dao.findById(id);

                    if (product != null) {
                        System.out.println(product);
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 3:
                    List<Student> products = dao.findAll();

                    for (Student p : products) {
                        System.out.println(p);
                    }
                    break;

                case 4:
                    Student p2 = new Student();

                    System.out.print("Enter Student Id: ");
                    p2.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter New Student Name: ");
                    p2.setName(sc.nextLine());

                    System.out.print("Enter New Student Email: ");
                    p2.setEmail(sc.nextLine());
                    
                    System.out.print("Enter New Student Course: ");
                    p2.setCourse(sc.nextLine());

                    System.out.print("Enter New Student Age: ");
                    p2.setAge(sc.nextInt());
                    
                    dao.update(p2);
                    System.out.println("Student Details Updated Successfully");
                    break;

                case 5:
                    System.out.print("Enter Student Id: ");
                    int deleteId = sc.nextInt();

                    dao.delete(deleteId);
                    System.out.println("Student Deleted Successfully");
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


