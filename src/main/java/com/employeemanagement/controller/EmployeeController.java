package com.employeemanagement.controller;

import com.employeemanagement.dto.EmployeeDTO;
import com.employeemanagement.serivce.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployee(){
        return ResponseEntity.ok(employeeService.getEmployeeList());
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable("employeeId") Long id){
      Optional<EmployeeDTO> employeeDto = employeeService.getEmployeeById(id);
      return employeeDto.map(newEmployeeDTO -> ResponseEntity.ok(newEmployeeDTO)).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO newEmployeeDTO= employeeService.createEmployee(employeeDTO);
        return new ResponseEntity<>(newEmployeeDTO, HttpStatus.CREATED);
    }

    @PutMapping("/update/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable("employeeId") Long employeeId, @RequestBody EmployeeDTO employeeDTO){
        return ResponseEntity.ok(employeeService.updateEmployee(employeeId, employeeDTO));
    }

    @DeleteMapping("/delete/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeId(@PathVariable("employeeId") Long employeeId){
        boolean gotDeleted = employeeService.deleteEmployee(employeeId);
        if(gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@PathVariable("employeeId") Long employeeId, @RequestBody Map<String, Object> update){
        EmployeeDTO employeeDTO =  employeeService.updatePartialEmployeeById(employeeId, update);
        if(employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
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
