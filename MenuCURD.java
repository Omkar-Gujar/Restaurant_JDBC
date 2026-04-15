package com.test;

import java.sql.*;
import java.util.Scanner;

public class MenuCURD {
    static Connection con;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Restaurant",
                "root",
                "Gujar@12"
            );

            int choice;
            do {
                System.out.println("\n------RESTAURANT'S MENU-------");
                System.out.println("1.INSERT DISH");
                System.out.println("2.DISPLAY MENU");
                System.out.println("3.UPDATE MENU");
                System.out.println("4.DELETE DISH");
                System.out.println("5.EXIT");
                System.out.print("Enter Choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        insertMenu(sc);
                        break;

                    case 2:
                        displayMenu();
                        break;

                    case 3:
                        updateMenu(sc);
                        break;

                    case 4:
                        deleteMenu(sc);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 5);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // INSERT
    static void insertMenu(Scanner sc) throws Exception {
        System.out.print("Enter ID: ");
        int fid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter NAME: ");
        String name = sc.nextLine();
        
        System.out.print("Enter QUANTITY: ");
        String qty = sc.nextLine();
        
        System.out.print("Enter TYPE: ");
        String type = sc.nextLine();

        System.out.print("Enter RATE: ");
        int age = sc.nextInt();

        String sql = "INSERT INTO menu VALUES (?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, fid);
        ps.setString(2, name);
        ps.setString(3, qty);
        ps.setString(4, type);
        ps.setInt(5, age);

        ps.executeUpdate();

        System.out.println("Record Inserted Successfully");
    }

    // DISPLAY
    static void displayMenu() throws Exception {
        String sql = "SELECT * FROM menu";
        Statement stmt = con.createStatement();

        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("fid"));
            System.out.println("NAME: " + rs.getString("name"));
            System.out.println("QUANTITY: " + rs.getString("qty"));
            System.out.println("TYPE: " + rs.getString("type"));
            System.out.println("RATE: " + rs.getInt("rate"));
            System.out.println("----------------------");
        }
    }

    // UPDATE
    static void updateMenu(Scanner sc) throws Exception {
        System.out.print("Enter DISH'S ID to update: ");
        int cid = sc.nextInt();

        System.out.print("Enter Dish's New RATE: ");
        int newrate = sc.nextInt();

        String sql = "UPDATE menu SET rate=? WHERE fid=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, newrate);
        ps.setInt(2, cid);

        ps.executeUpdate();

        System.out.println("Record Updated Successfully");
    }

    // DELETE
    static void deleteMenu(Scanner sc) throws Exception {
        System.out.print("Enter DISH'S ID to delete: ");
        int cid = sc.nextInt();

        String sql = "DELETE FROM menu WHERE fid=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, cid);

        ps.executeUpdate();

        System.out.println("Record Deleted Successfully");
    }
}