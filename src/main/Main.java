/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author 23023590
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("****************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit ");
        String start = sc.nextLine();

        if (!start.equals("1")) {
            Products.ExitApplication();
        }

        while (true) {
            Products.DisplayMenu();
            String choice = sc.nextLine();
            switch (choice) {
                case "1": Products.CaptureProduct(); break;
                case "2": Products.SearchProduct(); break;
                case "3": Products.UpdateProduct(); break;
                case "4": Products.DeleteProduct(); break;
                case "5": Products.PrintReport(); break;
                case "6": Products.ExitApplication(); break;
                default: System.out.println("Invalid menu option."); break;
            }
        }
    }
}