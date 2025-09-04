package com.example.demo.dao;

import com.example.demo.model.Sdetails;
import com.example.demo.model.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {


        public void save3(Student teacher) {

        String url = "jdbc:mysql://localhost:3306/number_management";
        String dbusername = "root";
        String dbpassword = "root";
        String insertquery = "insert into teacher(studentname , password) values(?,?)";

        //public String readFileContent(String fileName) throws IOException {
        //Path filepath = Paths.get(BASE_PATH + fileName);

        try (Connection con = DriverManager.getConnection(url, dbusername, dbpassword);
             PreparedStatement pstmt = con.prepareStatement(insertquery)) {
            //pstmt.setString(1, "admin");
            pstmt.setString(1, teacher.getUsername());
            pstmt.setString(2, teacher.getPassword());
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



        public boolean validate1(String username, String password) {
        String url = "jdbc:mysql://localhost:3306/number_management";
        String dbusername = "root";
        String dbpassword = "root";

        String insertquery = "select count(*) from teacher where studentname=? and password=?";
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

    public static List<Sdetails> getdetailsBystudentUsername(String studentname) {
        List<Sdetails> sdetails = new ArrayList<>();
        String url = "jdbc:mysql://localhost:3306/number_management";
        String dbusername = "root";
        String dbpassword = "root";
        String sql = "SELECT * FROM marks WHERE studentname = ?";
        try (Connection con = DriverManager.getConnection(url, dbusername, dbpassword);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentname);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Sdetails inv = new Sdetails();
                    inv.setid(rs.getString("id"));
                    inv.setsubject(rs.getString("subject"));
                    inv.setinstitution(rs.getString("institution"));
                    inv.setmarks(rs.getInt("marks"));
                    inv.setpercentage(rs.getDouble("percentage"));
                    inv.setstudentname(rs.getString("studentname"));
                    sdetails.add(inv);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sdetails;
    }
}








