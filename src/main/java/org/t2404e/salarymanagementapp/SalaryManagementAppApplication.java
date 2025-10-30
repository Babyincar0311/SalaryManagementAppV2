package org.t2404e.salarymanagementapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.t2404e.salarymanagementapp.Entity.Employee;
import org.t2404e.salarymanagementapp.Repository.EmployeeRepository;

@SpringBootApplication
public class SalaryManagementAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(SalaryManagementAppApplication.class, args);
    }

}