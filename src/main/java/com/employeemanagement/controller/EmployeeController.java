package com.employeemanagement.controller;

import com.employeemanagement.dto.EmployeeDTO;
import com.employeemanagement.serivce.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/get")
    public List<EmployeeDTO> getAllEmployee(){
       return employeeService.getEmployeeList();
    }

    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable("employeeId") Long id){
       return employeeService.getEmployeeById(id);
    }

    @PostMapping("/create")
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO){
        return employeeService.createEmployee(employeeDTO);
    }

    @PutMapping("/update/{employeeId}")
    public EmployeeDTO updateEmployee(@PathVariable("employeeId") Long employeeId, @RequestBody EmployeeDTO employeeDTO){
        return employeeService.updateEmployee(employeeId, employeeDTO);
    }

    @DeleteMapping("/delete/{employeeId}")
    public boolean deleteEmployeeId(@PathVariable("employeeId") Long employeeId){
        return employeeService.deleteEmployee(employeeId);
    }

    @PatchMapping("/{employeeId}")
    public EmployeeDTO updatePartialEmployeeById(@PathVariable("employeeId") Long employeeId, @RequestBody Map<String, Object> update){
        return  employeeService.updatePartialEmployeeById(employeeId, update);
    }
//
//    //
////    @GetMapping("/getSecretMessage")
////    public String getSecretMessage() {
////        return "Secret Message: sssa@";
////    }
////    @GetMapping("/{employeeId}")
////    public List<EmployeeEntity> getEmployeeById(@PathVariable Long employeeId){
//////        return new EmployeeDTO(employeeId,"Harjeet Singh","harjeet@gmail.com",30, LocalDate.of(2026,11,15),true);
////        return employeeRepository.findAll();
////    }
//@GetMapping("")
//public List<EmployeeEntity> getEmployeeById(){
////        return new EmployeeDTO(employeeId,"Harjeet Singh","harjeet@gmail.com",30, LocalDate.of(2026,11,15),true);
//    return employeeRepository.findAll();
//}
//
//    @GetMapping("age")
//    public String getEmployeeAge(@RequestParam(required = false) Integer age, @RequestParam(required = false, name = "inputSort") String sortBy){
//        return "Hi my age is "+age+" and my name is "+sortBy;
//    }
//
//    @PostMapping
//    public EmployeeDTO createEmployeeDetails(@RequestBody EmployeeDTO employeeDTO){
//        employeeDTO.setId(100L);
//        return employeeDTO;
//    }
}
