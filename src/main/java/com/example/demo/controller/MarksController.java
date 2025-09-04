package com.example.demo.controller;

import com.example.demo.dao.StudentDAO;
import com.example.demo.dao.UserDAO;
import com.example.demo.model.Sdetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.DBService;
import service.FileReaderService;


import java.util.Base64;
import java.util.List;

import static com.example.demo.dao.StudentDAO.getdetailsBystudentUsername;


@RestController
    @RequestMapping("/mb")
    public class MarksController {

    DBService dbService = new DBService();

    @GetMapping("/marksEntry")
    public String addMarks(@RequestParam String subject, @RequestParam String institution,
                           @RequestParam int marks, @RequestParam double percentage, @RequestParam String studentname) {

        try {
            dbService.save2(subject, institution, marks, percentage, studentname);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }

    @GetMapping("/getTeacher")
    public List<Sdetails> getTeacher() {

        DBService dbService = new DBService();

        // return dbService.getInvestment();
        return dbService.getAllTeacher();
    }

    @GetMapping("/studentTable")
    public String getstudentTable(@RequestParam String token) {

        //List<Investment> investments = getInvestments();
        try {
            FileReaderService fileReaderService = new FileReaderService();
            //return fileReaderService.readFileContent(filename);
            Base64.Decoder decoder = Base64.getDecoder();
            byte[] decodedBytes = decoder.decode(token);
            String decodeString = new String(decodedBytes);
            String[] crdentials = decodeString.split(":", 2);
            String username = null;
            String password = null;
            if (crdentials.length == 2) {
                username = crdentials[0];
                password = crdentials[1];
            }

            StudentDAO studentDAO = new StudentDAO();
            // InvestmentService investmentService = new InvestmentService();
            if (!studentDAO.validate1(username, password)) {
                return "you are not authorized to visit this page";
            }


            List<Sdetails> studentdetails = getdetailsBystudentUsername(username);


            //Object investmentList;
           /* Map<String, String> credentials = fileReaderService.readConfigFile();
            if (!credentials.containsKey(username) || !credentials.get(username).equals(password)) {
                return "You are not authorised to visit this page.";
            }
            List<Investment> userinvestments = new ArrayList<>();
            String FILE_PATH = "D:\\work\\db\\investment.csv";
            try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
                String line;
                br.readLine();
                while ((line = br.readLine()) != null) {
                    String[] values = line.split(",");
                    if (values.length >= 6 && values[5].trim().equals(username)) {
                        Investment investment = new Investment();
                        investment.setid(values[0].trim());
                        investment.settype(values[1].trim());
                        investment.setinstitute(values[2].trim());
                        investment.setamount(Double.parseDouble(values[3].trim()));
                        investment.setroi(Double.parseDouble(values[4].trim()));
                        investment.setusername(values[5].trim());
                    }

                }
            } catch (IOException e) {
                e.printStackTrace();
                return "Error reading the investment file.";

            }
            InvestmentService investmentService = new InvestmentService();*/
            String html = "\n" +
                    "   <table border=1>\n" +
                    "    <tr>\n" +
                    "        <th>Id</th>\n" +
                    "        <th>subject</th>\n" +
                    "        <th>institution</th>\n" +
                    "        <th>marks</th>\n" +
                    "        <th>percentage</th>\n" +
                    "    </tr>";
            for (Sdetails sdetails : studentdetails) {

                html = html + "<tr>";
                html = html + "<td>" + sdetails.getid() + "</td>";
                html = html + "<td>" + sdetails.getsubject() + "</td>";//html = html + "<td>" + "FD" + "</td>";
                html = html + "<td>" + sdetails.getinstitution() + "</td>";
                html = html + "<td>" + sdetails.getmarks() + "</td>";
                html = html + "<td>" + sdetails.getpercentage() + "</td>";
            }


            html += "</table>";
            return html;


        } catch (Exception e) {
            e.printStackTrace();
            return "you are not authorised to visit this page ";
        }
    }
}


