package service;

import com.example.demo.model.Sdetails;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Service

public class DBService {




    /*public static final String FILE_PATH = "D:\\work\\db\\investment.csv";
    // public static final String FILE_PATH = "D:\\work\\db\\investment1.csv";

    public  void createInvestment(String type, String institution, double amount, double roi,String username) {
        int id = 0;
        // Step 1: Read file and find max ID
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("id")) {
                    String[] parts = line.split(",");
                    try {
                        int currentId = Integer.parseInt(parts[0].trim());
                        if (currentId > id) {
                            id = currentId;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid ID format: " + parts[0]);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
        id++; // Step 2: Increment ID for the new entry
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(id + "," + type + "," + institution + "," + amount + "," + roi + "," + username);
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Failed to write to file", e);
        }
    }

    public List<Investment> getInvestment() {

        List<Investment> investments = new ArrayList<>();
        String line;


        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {

            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                Investment investment = new Investment();
                investment.setid(values[0].trim());
                investment.settype(values[1].trim());
                investment.setinstitute(values[2].trim());
                investment.setamount(Double.parseDouble(values[3].trim()));
                investment.setroi(Double.parseDouble(values[4].trim()));
                investments.add(investment);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return investments;
    }
}*/

    //public void save1(String type, String institution, double amount, double roi, String username) {
    public void save2(String subject, String institution, int marks, double percentage, String studentname) {
        String url = "jdbc:mysql://localhost:3306/number_management";
        String dbUsername = "root";
        String dbPassword = "root";

        String insertQuery = "INSERT INTO marks (subject, institution, marks, percentage, studentname) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
             PreparedStatement pstmt = con.prepareStatement(insertQuery)) {

            pstmt.setString(1, subject);
            pstmt.setString(2, institution);
            pstmt.setInt(3, marks);
            pstmt.setDouble(4, percentage);
            pstmt.setString(5, studentname);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted into marks table");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to insert into database", e);
        }
    }


    public List<Sdetails> getAllTeacher() {
        List<Sdetails> studentdetails = new ArrayList<>();
        String url = "jdbc:mysql://localhost:3306/number_management";
        String dbUsername = "root";
        String dbPassword = "root";

        String sql = "SELECT * FROM marks";

        // try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
        //    PreparedStatement pstmt = con.prepareStatement(sql)){
        //    try (ResultSet rs = pstmt.executeQuery()) {
            try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
                 PreparedStatement pstmt = con.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {


                while (rs.next()) {
                    Sdetails sdetails = new Sdetails();
                    sdetails.setid(String.valueOf(rs.getInt("id")));
                    sdetails.setsubject(rs.getString("subject"));
                    sdetails.setinstitution(rs.getString("institution"));
                    sdetails.setmarks(rs.getInt("marks"));
                    sdetails.setpercentage(rs.getDouble("percentage"));
                    sdetails.setstudentname(rs.getString("studentname"));

                    studentdetails.add(sdetails);
                }


            }catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to fetch studentdetails from DB", e);
            }

            return studentdetails;
        }
    }



