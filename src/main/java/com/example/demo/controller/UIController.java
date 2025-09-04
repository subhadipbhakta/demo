package com.example.demo.controller;

import com.example.demo.dao.UserDAO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Base64;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import service.FileReaderService;

import java.net.URI;
import java.util.Base64;
import java.util.Map;

//import static java.lang.StringUTF16.replace;


    @RestController
    @RequestMapping("/UI")
    public class UIController {


        @GetMapping("/{filename}")
        public String getUIWithoutLogin(@PathVariable String filename) {
            try {

                FileReaderService fileReaderService = new FileReaderService();
                //return fileReaderService.readFileContent(filename);
                if (filename.endsWith("teacherlogin.html") || filename.endsWith("registration.html")) {
                    return fileReaderService.readFileContent(filename);
                } else {
                    return "you are not authorised to visit this page ";
                }

            } catch (Exception e) {
                e.printStackTrace();
                return "you are not authorised to visit this page ";
            }
        }


        @GetMapping("/{token}/{filename}")
        public String getUIWithLogin(@PathVariable String token, @PathVariable String filename) {
            try {
                FileReaderService fileReaderService = new FileReaderService();

                //return fileReaderService.readFileContent(filename);
                Base64.Decoder decoder = Base64.getDecoder();
                byte[] decodedBytes = decoder.decode(token);
                String decodeString = new String(decodedBytes);
                String[] crredentials = decodeString.split(":", 2);
                String username = null;
                String password = null;
                if (crredentials.length == 2) {
                    username = crredentials[0];
                    password = crredentials[1];
                }

                //Object investmentList;
                //  Map<String, String> credentials = fileReaderService.readConfigFile();

                // if (credentials.containsKey(username) && credentials.get(username).equals(password)) {
                UserDAO userDAO = new UserDAO();
                if (userDAO.validate(username, password)) {
                    String content = fileReaderService.readFileContent(filename);
                    content = content.replace("{username}", username);

                    return content;


                } else {
                    return "you are not authorised to visit this page ";
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "you are not authorised to visit this page ";
            }

        }


    }












   /* @GetMapping("/{filename}")
    public String getTextFile(@PathVariable String filename) {
        try {
            DBService dbService = new DBService();
            return dbService.createInvestment(filename);
        } catch (Exception e) {
            return "Error reading file: " + e.getMessage();
        }
    }
}*/

