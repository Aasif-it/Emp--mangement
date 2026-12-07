package com.aasif.Emp_mangement.service;

import com.aasif.Emp_mangement.execption.DuplicateEmailException;
import com.aasif.Emp_mangement.execption.ResourceNotFoundExecption;
import com.aasif.Emp_mangement.model.Department;
import com.aasif.Emp_mangement.model.Employee;
import com.aasif.Emp_mangement.repository.DepartmentRepo;
import com.aasif.Emp_mangement.repository.EmployeeRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final DepartmentRepo departmentRepo;
    private final EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo, DepartmentRepo departmentRepo){
        this.employeeRepo=employeeRepo;
        this.departmentRepo = departmentRepo;
    }
    public Employee createEmployee(Employee employee) {
        if (employeeRepo.existsByEmail(employee.getEmail())){
            throw new DuplicateEmailException("Email already Exist"+employee.getEmail());
        }
        return employeeRepo.save(employee);
    }

    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();
    }

    public Employee getAllEmployeeById(Long id) {
        return employeeRepo.findById(id).orElseThrow(()-> new ResourceNotFoundExecption("Employee not found By id "+id) );

    }

    public Employee updateEmployee(Long id, Employee updateEmployee) {
       Employee existingEmployee =  employeeRepo.findById(id)
               .orElseThrow(()-> new ResourceNotFoundExecption("Employee not found by id"+id));
       
       if (employeeRepo.existsByEmailAndIdNot(updateEmployee.getEmail(),id)){
           throw new DuplicateEmailException("Email already Exist " + updateEmployee.getEmail());
       }

       existingEmployee.setName(updateEmployee.getName());
       existingEmployee.setEmail(updateEmployee.getEmail());
       existingEmployee.setDesignation(updateEmployee.getDesignation());
       existingEmployee.setJoiningDate(updateEmployee.getJoiningDate());
       existingEmployee.setPhone(updateEmployee.getPhone());
       existingEmployee.setSalary(updateEmployee.getSalary());
       existingEmployee.setStatus(updateEmployee.getStatus());

       return employeeRepo.save(existingEmployee);
    }

    public void deleteEmployee(Long id) {
        Employee existingEmployee = employeeRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundExecption("Employee id not find "+ id));
        employeeRepo.delete(existingEmployee);

    }
    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        return employeeRepo.findByDepartment_Id(departmentId);
    }

    public Employee assignDepartment(Long employeeId,Long departmentId){
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundExecption("Employee not found "+employeeId));

        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(()->new ResourceNotFoundExecption("Depart not found "+departmentId));

        employee.setDepartment(department);
        return employeeRepo.save(employee);
     }

     public List<Employee> searchEmployeeByName(String name){
        return employeeRepo.findByNameContainingIgnoreCase(name);
     }

     public List<Employee> searchEmployeeByDesignation(String designation) {
         return employeeRepo.findByDesignationContainingIgnoreCase(designation);
     }

     public Page<Employee> getEmployeeWithPagination(int size, int page){
         Pageable pageable = PageRequest.of(page,size);
        return employeeRepo.findAll(pageable);
    }
    public List<Employee> sortEmployees(String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return employeeRepo.findAll(sort);
    }
    public Employee updateEmployeeStatus(Long id, String status) {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExecption(
                        "Employee not found with id: " + id
                ));

        employee.setStatus(status.toUpperCase());

        return employeeRepo.save(employee);
    }

}
