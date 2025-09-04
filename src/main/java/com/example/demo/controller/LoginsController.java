package com.example.demo.controller;


import com.example.demo.dao.StudentDAO;
import com.example.demo.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.FileReaderService;

import java.net.URI;
import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("/userr")

public class LoginsController {

    @GetMapping("/studentlogin")
    public String processLoginPagee(@RequestParam String studentname, @RequestParam String password) {

         FileReaderService fileReaderService = new FileReaderService();
        Map<String, String> credentialMap = fileReaderService.readConfigFile();
        //  if (credentialMap.containsKey(username) && credentialMap.get(username).equals(password)) {
        //   String inputString = username + ":" + password;
        //       String encoded = Base64.getEncoder().encodeToString(inputString.getBytes());
       // Base64.Encoder encoder = Base64.getEncoder();
        StudentDAO dao = new StudentDAO();
        if (dao.validate1(studentname, password)) {
           String  inputString = studentname + ":" + password;
            String encoded = Base64.getEncoder().encodeToString(inputString.getBytes());


           // return ResponseEntity.status(HttpStatus.FOUND).location(URI.create("http://localhost:8080/VI/" + encoded + "/marksEntry.html")).build();
            return encoded;
            //return inputString;

        } else {
             return "fail";
           // return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }


    @GetMapping("/studentregistration")
    public String processregg(@RequestParam String username, @RequestParam String password) {

        try {
            // FileReaderService fileReaderService = new FileReaderService();
            StudentDAO dao = new StudentDAO();
            dao.save3(new Student(username, password));
            // fileReaderService.readFileContent(username, password);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }

}

