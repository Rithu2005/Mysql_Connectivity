package com.example.demo1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Update {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost/demo1";
        String username = "root";
        String password = "rootroot";

        //Establishing connection
        Connection c = DriverManager.getConnection(url, username, password);

//        String str = "update user set name=? where id=?";
//
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter the id value where name to be updated");
//        int id = s.nextInt();
//        s.nextLine();
//        System.out.println("Enter the name name to set");
//        String name = s.nextLine();
//
//        //Ceating the statment
//        PreparedStatement p = c.prepareStatement(str);
//        p.setInt(2, id);
//        p.setString(1,name);
        String str = "update Practice set Mobile_Number=? where name=?";

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the name value where Mobile Number to be updated");
        String name = s.next();
        s.nextLine();
        System.out.println("Enter the Mobile Number to set");
        String Mobile_Number = s.nextLine();

        //Ceating the statment
        PreparedStatement p = c.prepareStatement(str);
        p.setString(2, name);
        p.setString(1,Mobile_Number);

        int e = p.executeUpdate();
        if(e > 0) {
            System.out.println("Updation Sucessfull");
        }
        else {
            System.out.println("Updation Failiure");
        }
    }
}
