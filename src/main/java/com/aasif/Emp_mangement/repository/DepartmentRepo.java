package com.aasif.Emp_mangement.repository;

import com.aasif.Emp_mangement.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Long> {

    List<Department> id(Long id);
}
