package com.example.demo1;

import java.sql.*;

public class Display {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost/demo1";
        String username = "root";
        String password = "rootroot";

        //Establishing connection
        Connection c = DriverManager.getConnection(url, username, password);

        //executing sql statement
        Statement st = c.createStatement();

//       String str = "select * from user";
       String str = "select * from Practice";

        ResultSet rs = st.executeQuery(str);

        while(rs.next()) {
//       System.out.println(rs.getInt(1)+ " "+ rs.getString(2));
         System.out.println(rs.getInt(1)+ "  "+ rs.getString(2)+"  "+rs.getInt(3)+ "  "+ rs.getString(4));
        }
    }
}
