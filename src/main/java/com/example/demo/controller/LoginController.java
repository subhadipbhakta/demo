package com.example.demo.controller;

import com.example.demo.dao.StudentDAO;
import com.example.demo.dao.UserDAO;
import com.example.demo.model.Student;
import com.example.demo.model.User;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
//import service.FileReaderService;

import java.net.URI;
import java.util.Base64;
@RestController
@RequestMapping("/user")

public class LoginController {


    @GetMapping("/register")
    public String register() {
        return "Hello hi";
    }


    @GetMapping("/loginn/{name}")
    public String loginn(@PathVariable(name = "name") String name) {
        return name;
    }

    @GetMapping("/loginn")
    public String login(@RequestParam String username, @RequestParam String password) {
        return "Hello" + username;
        //return name
    }

    @GetMapping("/teacherlogin")
    public ResponseEntity<Object> processLoginPage(@RequestParam String username, @RequestParam String password) {
        // FileReaderService fileReaderService = new FileReaderService();
        // Map<String, String> credentialMap = fileReaderService.readConfigFile();
        //  if (credentialMap.containsKey(username) && credentialMap.get(username).equals(password)) {
        //   String inputString = username + ":" + password;
        //       String encoded = Base64.getEncoder().encodeToString(inputString.getBytes());
        UserDAO n1 = new UserDAO();
        if (n1.validate(username, password)) {
            String inputString = username + ":" + password;
            String encoded = Base64.getEncoder().encodeToString(inputString.getBytes());

            return ResponseEntity.status(HttpStatus.FOUND).location(URI.create("http://localhost:8080/UI/" + encoded + "/marksEntry.html")).build();

        } else {
            // return "fail";
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }


    @GetMapping("/registration")
    public String processreg(@RequestParam String username, @RequestParam String password) {

        try {
            // FileReaderService fileReaderService = new FileReaderService();
            UserDAO dao = new UserDAO();
            dao.save(new User(username, password));
            // fileReaderService.readFileContent(username, password);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }

}