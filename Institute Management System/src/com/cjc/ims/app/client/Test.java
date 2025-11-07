package com.cjc.ims.app.client;

import java.util.Scanner;
import com.cjc.ims.app.controller.InstituteController;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InstituteController controller = new InstituteController();
        int ch = 0;

        while(true) {
            System.out.println("---- IMS Menu ----");
            System.out.println("1. Add Course");
            System.out.println("2. View Course");
            System.out.println("3. Add Faculty");
            System.out.println("4. View Faculty");
            System.out.println("5. Add Batch");
            System.out.println("6. View Batch");
            System.out.println("7. Add Student");
            System.out.println("8. View Student");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            if (ch == 1) {
               controller.addcourse();
            }
            else if (ch == 2) {
               controller.viewcourse();
            } 
            else if (ch == 3) {
                controller.addFaculty();
            } 
            else if (ch == 4) {
                controller.viewFaculty();
            } 
            else if (ch == 5) {
                controller.addBatch();
            } 
            else if (ch == 6) {
                controller.viewBatch();
            } 
            else if (ch == 7) {
                controller.addStudent();
            } 
            else if (ch == 8) {
                controller.viewStudent();
            } 
            else if (ch == 9) {
                System.out.println("Exiting...");
            } 
            else {
                System.out.println("Invalid choice! Please try again.");
            }

        }
    }
}
