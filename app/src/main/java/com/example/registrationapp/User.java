package com.example.registrationapp;

import java.util.Objects;

public class User {
    public String username;
    private String password;
    public String email;
    public String address;
    public String phone;
    public int age;
    public Gender gender;
    public boolean sendMarketing;

    public User(String username, String password, String email, String address, String phone, int age, Gender gender, boolean sendMarketing) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.address = address;
        this.phone = phone;
        this.age = age;
        this.gender = gender;
        this.sendMarketing = sendMarketing;
    }

    public boolean verifyCredentials(String password) {
        return Objects.equals(password, this.password);
    }
}
