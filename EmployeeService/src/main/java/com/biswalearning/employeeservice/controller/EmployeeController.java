package com.biswalearning.employeeservice.controller;


import com.biswalearning.employeeservice.model.Employee;
import com.biswalearning.employeeservice.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeRepository repository;

    @PostMapping
    public Employee add(@RequestBody Employee employee){
        logger.info("Employee added: {}", employee);
        return repository.add(employee);
    }

    @GetMapping
    public List<Employee> findAll(){
        logger.info("Employee findAll");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable Long id){
        logger.info("Employee findById: id={}", id);
        return repository.findById(id);
    }

    @GetMapping("/department/{departmentId}")
    public List<Employee> findByDepartment(@PathVariable("departmentId") Long departmentId){
        logger.info("Employee findByDepartment: departmentId={}", departmentId);
        return repository.findByDepartment(departmentId);
    }

}
