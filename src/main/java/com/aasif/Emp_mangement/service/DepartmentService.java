package com.aasif.Emp_mangement.service;

import com.aasif.Emp_mangement.execption.ResourceNotFoundExecption;
import com.aasif.Emp_mangement.model.Department;
import com.aasif.Emp_mangement.repository.DepartmentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepo departmentRepo;

    public DepartmentService(DepartmentRepo departmentRepo){
        this.departmentRepo=departmentRepo;
    }

    public Department createDepartment(Department department){
        return departmentRepo.save(department);
    }

    public Department getDepartmentById(Long id){
        return departmentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundExecption("Department not find " + id));
    }

    public List<Department> getAllDepartments(){
        return departmentRepo.findAll();
    }
}
