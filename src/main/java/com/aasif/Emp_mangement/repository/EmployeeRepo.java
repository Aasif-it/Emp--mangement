package com.aasif.Emp_mangement.repository;

import com.aasif.Emp_mangement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {

    Iterable<Long> id(Long id);
}
