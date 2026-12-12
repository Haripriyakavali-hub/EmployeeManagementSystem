package com.example.employeemanagement;

import com.example.employeemanagement.config.RequiredEnvironment;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        RequiredEnvironment.get("DB_USERNAME");
        RequiredEnvironment.get("DB_PASSWORD");
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }
}
