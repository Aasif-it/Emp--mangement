package com.aasif.Emp_mangement.repository;

import com.aasif.Emp_mangement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {

    List<Employee> findByDepartment_Id(Long departmentId);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    List<Employee> findByNameContainingIgnoreCase(String name);
    List<Employee> findByDesignationContainingIgnoreCase(String designation);
}