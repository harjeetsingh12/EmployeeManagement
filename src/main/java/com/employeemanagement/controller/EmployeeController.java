package com.employeemanagement.controller;

import com.employeemanagement.dto.EmployeeDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
//
//    @GetMapping("/getSecretMessage")
//    public String getSecretMessage() {
//        return "Secret Message: sssa@";
//    }
    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId){
        return new EmployeeDTO(employeeId,"Harjeet Singh","harjeet@gmail.com",30, LocalDate.of(2026,11,15),true);
    }

    @GetMapping("age")
    public String getEmployeeAge(@RequestParam(required = false) Integer age, @RequestParam(required = false, name = "inputSort") String sortBy){
        return "Hi my age is "+age+" and my name is "+sortBy;
    }

    @PostMapping
    public EmployeeDTO createEmployeeDetails(@RequestBody EmployeeDTO employeeDTO){
        employeeDTO.setId(100L);
        return employeeDTO;
    }
}
