package com.aasif.Emp_mangement.controller;

import com.aasif.Emp_mangement.model.Employee;
import com.aasif.Emp_mangement.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeService employeeService;

   public EmployeeController(EmployeeService employeeService){
       this.employeeService=employeeService;

   }

    //Create Employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee savedEmployee  = employeeService.createEmployee(employee);
        return new  ResponseEntity<>(
                savedEmployee,
        HttpStatus.CREATED
        );
    }

    // get data
    @GetMapping
    public List<Employee> getAllEmployee(){
       return employeeService.getAllEmployee();
    }

    //get data by id
    @GetMapping("/{id}")
    public Employee getAllEmployeeById(@PathVariable Long id){
        return employeeService.getAllEmployeeById(id);
    }

    //update operations
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee employee){
       return employeeService.updateEmployee(id,employee);
    }

    //delete api
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
       employeeService.deleteEmployee(id);
       return "Delete Employee Successful";
    }

    @GetMapping("/department/{departmentId}")
    public List<Employee> getEmployeesByDepartment(
            @PathVariable Long departmentId) {

        return employeeService.getEmployeesByDepartment(departmentId);
    }
    @PutMapping("/{employeeId}/department/{departmentId}")
    public Employee assignDepartment(@PathVariable Long employeeId, @PathVariable Long departmentId ){
       return employeeService.assignDepartment(employeeId,departmentId);
    }
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployeeByName(@RequestParam String name){
        return ResponseEntity.ok(employeeService.searchEmployeeByName(name));
    }
    @GetMapping("/search/designation")
    public ResponseEntity<List<Employee>> searchEmployeeByDesignation(@RequestParam String designation) {
       return ResponseEntity.ok(employeeService.searchEmployeeByDesignation(designation));
    }

    @GetMapping("/pagination")
    public ResponseEntity<Page<Employee>> getEmployeeWithPagination(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
       return ResponseEntity.ok(employeeService.getEmployeeWithPagination(page,size));
    }
    @GetMapping("/sort")
      public ResponseEntity<List<Employee>> sortEmployee(@RequestParam(defaultValue = "salary") String sortBy,@RequestParam(defaultValue = "asc") String direction){
       return ResponseEntity.ok(employeeService.sortEmployees(sortBy,direction));

   }
   @PutMapping("/{id}/status")
    public ResponseEntity<Employee> updateEmployeeStatus(@PathVariable Long id, @RequestParam String status ){
       
   return  ResponseEntity.ok(employeeService.updateEmployeeStatus(id,status));
   }


}





