package com.example.estudo_crud.repository;

import com.example.estudo_crud.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
