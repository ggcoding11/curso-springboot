package com.example.estudo_crud.controller;

import com.example.estudo_crud.model.Department;
import com.example.estudo_crud.model.User;
import com.example.estudo_crud.service.DepartmentService;
import com.example.estudo_crud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService service;

    @GetMapping
    public ResponseEntity<List<Department>> listAll() {
        List<Department> request = service.listAll();

        return ResponseEntity.ok(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> listById(@PathVariable Long id) {
        Department request = service.listById(id).get();

        return ResponseEntity.ok(request);
    }

    @PostMapping
    public ResponseEntity<Department> save(@RequestBody Department department, @RequestParam Long userId) {
        Department request = service.save(department, userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(request);
    }

    @PostMapping("/newUser")
    public ResponseEntity<Department> saveWithNewUser(@RequestBody Department department, @RequestParam String username) {
        Department request = service.saveWithNewUser(department, username);

        return ResponseEntity.status(HttpStatus.CREATED).body(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@RequestBody Department department, @PathVariable Long id) {
        Department request = service.update(department, id);

        return ResponseEntity.ok(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}