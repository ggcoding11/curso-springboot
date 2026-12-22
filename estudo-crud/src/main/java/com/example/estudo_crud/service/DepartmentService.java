package com.example.estudo_crud.service;

import com.example.estudo_crud.model.Department;
import com.example.estudo_crud.model.User;
import com.example.estudo_crud.repository.DepartmentRepository;
import com.example.estudo_crud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository repository;

    public List<Department> listAll() {
        return repository.findAll();
    }

    public Optional<Department> listById(Long id) {
        return repository.findById(id);
    }

    public Department save(Department department) {
        return repository.save(department);
    }

    public Department update(Department department, Long id) {
        Department antigo = repository.findById(id).get();

        antigo.setName(department.getName());
        return repository.save(antigo);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
