package com.example.demo1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class delete {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost/demo1";
        String username = "root";
        String password = "rootroot";

        //Establishing connection
        Connection c = DriverManager.getConnection(url, username, password);

//        String str = "delete from user where id=?";
        String str = "delete from Practice where Employee_id=?";

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the id value where name to be deleted");
        int Employee_id = s.nextInt();

        //Ceating the statment
        PreparedStatement p = c.prepareStatement(str);

        p.setInt(1, Employee_id);
        //p.setString(1,name);

        int e = p.executeUpdate();
        if(e > 0) {
            System.out.println("Deletion Sucessfull");
        }
        else {
            System.out.println("Deletion Failiure");
        }
    }
}
