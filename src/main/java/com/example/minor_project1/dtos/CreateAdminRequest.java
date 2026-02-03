package com.example.minor_project1.dtos;

import com.example.minor_project1.models.Admin;
import jakarta.validation.constraints.NotBlank;

public class CreateAdminRequest {

    @NotBlank
    private String name;

    private String username;

    private String password;



    public CreateAdminRequest(String name) {
        this.name = name;
    }
    public CreateAdminRequest() {

    }

    public Admin converTo(){
        Admin admin=new Admin();
        admin.setName(name);

        return admin;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
