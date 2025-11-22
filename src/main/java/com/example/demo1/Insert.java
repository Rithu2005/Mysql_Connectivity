package com.example.demo1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Insert {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost/demo1";
        String username = "root";
        String password = "rootroot";

        //Establishing connection
        Connection b = DriverManager.getConnection(url, username, password);

//        String str = "insert into user values(?,?)";
//
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter the id");
//        int id = s.nextInt();
//        s.nextLine();
//        System.out.println("Enter the name");
//        String name = s.nextLine();


        String str = "insert into Practice values(?,?,?,?)";

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Employee_id:");
        int id = s.nextInt();
        s.nextLine();
        System.out.println("Enter the name:");
        String name = s.nextLine();
        System.out.println("Enter the age:");
        int age = s.nextInt();
        System.out.println("Enter your mobile number:");
        String Mobile_Number = s.next();

        //Ceating the statment
        PreparedStatement p = b.prepareStatement(str);
        p.setInt(1, id);
        p.setString(2,name);
        p.setInt(3,age);
        p.setString(4,Mobile_Number);

        int e = p.executeUpdate();
        if(e > 0) {
            System.out.println("Insertion Sucessfull");
        }
        else {
            System.out.println("Insertion Failiure");
        }
    }
}
