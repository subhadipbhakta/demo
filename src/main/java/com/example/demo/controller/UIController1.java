package com.example.demo.controller;


import com.example.demo.dao.StudentDAO;
import com.example.demo.dao.UserDAO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.FileReaderService;

import java.util.Base64;

@RestController
@RequestMapping("/VI")

public class UIController1 {

    @GetMapping("/{filename}")
    public String getVIWithoutLoginn(@PathVariable String filename) {
        try {

            FileReaderService fileReaderService = new FileReaderService();
            //return fileReaderService.readFileContent(filename);
            if (filename.endsWith("studentlogin.html") || filename.endsWith("studentregistration.html")) {
                return fileReaderService.readFileContent(filename);
            } else {
                return "you are not authorised to visit this page ";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "you are not authorised to visit this page ";
        }
    }

    /*@GetMapping("/{token}/{filename}")
    public String getVIWithLoginn(@PathVariable String token, @PathVariable String filename) {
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
            StudentDAO studentDAO = new StudentDAO();
            if (studentDAO.validate1(username, password)) {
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

    }*/

}
