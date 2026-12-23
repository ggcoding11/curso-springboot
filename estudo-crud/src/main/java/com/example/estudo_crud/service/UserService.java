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
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DepartmentService departmentService;

    public List<User> listAll() {
        return userRepository.findAll();
    }

    public Optional<User> listById(Long id) {
        return userRepository.findById(id);
    }

    public User save(User user, Long departmentId) {
        Department department = departmentService.listById(departmentId)
                .orElseThrow(() -> new RuntimeException("Departamento não encontrado"));

        user.setDepartment(department);

        return userRepository.save(user);
    }

    public User update(User user, Long id) {
        User antigo = userRepository.findById(id).get();

        antigo.setRole(user.getRole());
        antigo.setName(user.getName());
        antigo.setEmail(user.getEmail());
        antigo.setBirthDate(user.getBirthDate());

        return userRepository.save(antigo);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public User saveWithNewDept(User user, String departmentName) {
        Department department = new Department();
        department.setName(departmentName);

        departmentRepository.save(department);

        user.setDepartment(department);

        return userRepository.save(user);
    }
}
