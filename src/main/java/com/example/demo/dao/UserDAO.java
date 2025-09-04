package com.example.demo.dao;

import com.example.demo.model.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    public void save(User student) {

        String url = "jdbc:mysql://localhost:3306/number_management";
        String dbusername = "root";
        String dbpassword = "root";
        String insertquery = "insert into student(username , password) values(?,?)";

        //public String readFileContent(String fileName) throws IOException {
        //Path filepath = Paths.get(BASE_PATH + fileName);

        try (Connection con = DriverManager.getConnection(url, dbusername, dbpassword);
             PreparedStatement pstmt = con.prepareStatement(insertquery)) {
            //pstmt.setString(1, "admin");
            pstmt.setString(1, student.getUsername());
            pstmt.setString(2, student.getPassword());
            //pstmt.setString(2, "1234");
            //System.out.println("Enter username : ");
            //String username = br.readLine();
            //System.out.println("Enter password : ");
            //String password = br.readLine();


            int rowsaffected = pstmt.executeUpdate();
            System.out.println(rowsaffected);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



       public boolean validate(String username, String password) {
            String url = "jdbc:mysql://localhost:3306/number_management";
            String dbusername = "root";
            String dbpassword = "root";

            String insertquery = "select count(*) from student where username=? and password=?";
            try (Connection con = DriverManager.getConnection(url, dbusername, dbpassword);
                 PreparedStatement pstmt = con.prepareStatement(insertquery)) {
                pstmt.setString(1, username);
                pstmt.setString(2, password);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1) > 0;
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }

    }
