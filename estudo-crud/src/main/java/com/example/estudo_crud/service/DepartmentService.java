package com.example.estudo_crud.service;

import com.example.estudo_crud.model.Department;
import com.example.estudo_crud.model.User;
import com.example.estudo_crud.repository.DepartmentRepository;
import com.example.estudo_crud.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    public List<Department> listAll() {
        return departmentRepository.findAll();
    }

    public Optional<Department> listById(Long id) {
        return departmentRepository.findById(id);
    }

    @Transactional
    public Department save(Department department, Long userId) {
        User user = userService.listById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        department.getUsers().add(user);
        user.setDepartment(department);

        userRepository.save(user);
        return departmentRepository.save(department);
    }

    public Department saveWithNewUser(Department department, String username) {
        User user = new User();

        user.


        department.getUsers().add(user);
        user.setDepartment(department);

        userRepository.save(user);
        return departmentRepository.save(department);
    }

    public Department update(Department department, Long id) {
        Department antigo = departmentRepository.findById(id).get();

        antigo.setName(department.getName());
        return departmentRepository.save(antigo);
    }

    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}
