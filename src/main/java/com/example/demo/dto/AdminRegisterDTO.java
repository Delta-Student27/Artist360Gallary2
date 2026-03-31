package com.example.demo.dto;

public class AdminRegisterDTO {
    private String name;
    private String email;
    private String password;
    private String adminSecretKey;

    public AdminRegisterDTO() {}

    public AdminRegisterDTO(String name, String email, String password, String adminSecretKey) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.adminSecretKey = adminSecretKey;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAdminSecretKey() {
        return adminSecretKey;
    }

    public void setAdminSecretKey(String adminSecretKey) {
        this.adminSecretKey = adminSecretKey;
    }
}
