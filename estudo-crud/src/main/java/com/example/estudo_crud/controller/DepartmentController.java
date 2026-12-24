package com.example.estudo_crud.controller;

import com.example.estudo_crud.model.Department;
import com.example.estudo_crud.model.User;
import com.example.estudo_crud.repository.DepartmentRepository;
import com.example.estudo_crud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @PostMapping
    public Department save(@RequestBody Department department, @RequestParam String username) {
        User user = new User();

        user.setName(username);
        user.setDepartment(department);
        department.getUsers().add(user);


        userRepository.save(user);
        return departmentRepository.save(department);
    }
}
