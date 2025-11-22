package com.example.demo1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class create {
    public static void main(String[] args) throws SQLException {
        System.out.println("Hello");

        String url = "jdbc:mysql://localhost/demo1";
        String username = "root";
        String password = "rootroot";

        //Establishing connection
        Connection c = DriverManager.getConnection(url, username, password);

        //executing sql statement
        Statement st = c.createStatement();
//        st.execute("create table user(id int primary key, name varchar(20))");
        st.execute("create table Practice(Employee_id int primary key, name varchar(20),Age int,Mobile_Number varchar(15))");
        System.out.println("success");
    }
}
