package com.example.demo.model;

public class Student {
    private String studentname;
    private String password;

    public Student() {
    }

    public Student(String studentname, String password) {
        this.studentname = studentname;
        this.password = password;
    }

    // Getters and setters
    public String getUsername() {
        return studentname;
    }

    public void setUsername(String studentname) {
        this.studentname = studentname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}


