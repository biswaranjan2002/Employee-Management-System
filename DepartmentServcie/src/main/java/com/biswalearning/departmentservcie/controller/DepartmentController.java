package com.biswalearning.departmentservcie.controller;

import com.biswalearning.departmentservcie.client.EmployeeClient;
import com.biswalearning.departmentservcie.model.Department;
import com.biswalearning.departmentservcie.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private static final Logger logger =
            LoggerFactory.getLogger(DepartmentController.class);


    @Autowired
    private DepartmentRepository repository;

    @Autowired
    private EmployeeClient employeeClient;


    @PostMapping
    public Department add(@RequestBody Department department){
        logger.info("Department added");
        return repository.addDepartment(department);
    }

    @GetMapping
    public List<Department> findAll(){
        logger.info("Department findAll");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Department findById(@PathVariable Long id){
        logger.info("Department findById");
        return repository.findById(id);
    }

    @GetMapping("/with-employees")
    public List<Department> findAllWithEmployees(){
        logger.info("Department find");
        List<Department> departments = repository.findAll();
        departments.forEach(department -> department
                .setEmployees(employeeClient.findByDepartment(department.getId())));

        return departments;
    }
}
