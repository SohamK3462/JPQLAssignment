package com.example.JPQLAssignment.Controller;


import com.example.JPQLAssignment.Entity.ApiResponse;
import com.example.JPQLAssignment.Entity.Employee;
import com.example.JPQLAssignment.Repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeRepo repo;

    @PostMapping("/addStudent")
    public ResponseEntity<ApiResponse<Employee>> employeeAdd(@RequestBody Employee employee)
    {
        repo.save(employee);
        ApiResponse<Employee> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Employee added successfully");
        response.setData(employee);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<List<Employee>>> getAll()
    {
        List<Employee> employees = repo.findAll();
        ApiResponse<List<Employee>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Employee fetched successfully");
        response.setData(employees);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/student/{id}")
    public ResponseEntity<ApiResponse<Employee>> getById(@PathVariable Integer id)
    {
        Employee employee = repo.findById(id).orElse(null);
        ApiResponse<Employee> response = new ApiResponse<>();

        if (employee != null) {
            response.setStatus(200);
            response.setMessage("Employee found successfully");
            response.setData(employee);
            return ResponseEntity.ok(response);
        } else {
            response.setStatus(404);
            response.setMessage("Employee not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }

    }

    @PatchMapping("/student/{id}")
    public ResponseEntity<ApiResponse<Employee>> updateById(@PathVariable Integer id , @RequestBody Employee newEmployee)
    {
        Employee employee = repo.findById(id).orElse(null);
        ApiResponse<Employee> response = new ApiResponse<>();

        if (employee != null) {
            if (newEmployee.getFirstName() != null)
                employee.setFirstName(newEmployee.getFirstName());
            if (newEmployee.getLastName() != null)
                employee.setLastName(newEmployee.getLastName());
            if (newEmployee.getDept() != null)
                employee.setDept(newEmployee.getDept());
            if (newEmployee.getSalary() != null)
                employee.setSalary(newEmployee.getSalary());

            repo.save(employee);
            response.setStatus(200);
            response.setMessage("Employee found successfully");
            response.setData(employee);
            return ResponseEntity.ok(response);
        } else {
            response.setStatus(404);
            response.setMessage("Employee not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }

    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<ApiResponse<Employee>> deleteById(@PathVariable Integer id)
    {
        Employee employee = repo.findById(id).orElse(null);
        ApiResponse<Employee> response = new ApiResponse<>();

        if (employee != null) {
            repo.deleteById(id);
            response.setStatus(200);
            response.setMessage("Employee deleted successfully");
            response.setData(employee);
            return ResponseEntity.ok(response);
        } else {
            response.setStatus(404);
            response.setMessage("Employee not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }

    }


    @GetMapping("/employees/byDept")
    public ResponseEntity<ApiResponse<List<Employee>>> getByDepartment(@RequestParam(required = false) String dept) {
        List<Employee> employees;

        if (dept != null) {
            employees = repo.findByDept(dept);
        } else {
            employees = repo.findAll();
        }

        ApiResponse<List<Employee>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Employees fetched successfully");
        response.setData(employees);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/employees/emails")
    public ResponseEntity<ApiResponse<List<String>>> getAllEmails() {

        List<String> employees = repo.findAllEmails();


        ApiResponse<List<String>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Employees fetched successfully");
        response.setData(employees);

        return ResponseEntity.ok(response);
    }



    @GetMapping("/employees/search")
    public ResponseEntity<ApiResponse<List<Employee>>> searchByName(@RequestParam(required = false) String firstName) {
        List<Employee> employees = repo.findByFirstName(firstName);

        ApiResponse<List<Employee>> response = new ApiResponse<>();

        if (employees != null && !employees.isEmpty()) {
            response.setStatus(200);
            response.setMessage("Employees found successfully");
            response.setData(employees);
            return ResponseEntity.ok(response);
        } else {
            response.setStatus(404);
            response.setMessage("No employees found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }


    @GetMapping("/employee/salary/{min}")
    public ResponseEntity<ApiResponse<List<Employee>>> getBySalary(@PathVariable Double min)
    {
        List<Employee> employee = repo.findBySalaryGreaterThan(min);
        ApiResponse<List<Employee>> response = new ApiResponse<>();

        if (employee != null) {
            response.setStatus(200);
            response.setMessage("Employee found successfully");
            response.setData(employee);
            return ResponseEntity.ok(response);
        } else {
            response.setStatus(404);
            response.setMessage("Employee not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }

    }

    @GetMapping("/employees/average-salary")
    public ResponseEntity<ApiResponse<Double>> getAverageSalary() {
        Double averageSalary = repo.getAverageSalary();

        ApiResponse<Double> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("Average salary fetched successfully");
        response.setData(averageSalary);

        return ResponseEntity.ok(response);
    }




}
