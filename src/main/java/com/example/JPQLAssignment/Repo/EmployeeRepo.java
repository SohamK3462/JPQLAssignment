package com.example.JPQLAssignment.Repo;

import com.example.JPQLAssignment.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {


    @Query("SELECT e FROM Employee e WHERE e.dept = ?1")
    List<Employee> findByDept(String dept);

    @Query("SELECT e.email FROM Employee e")
    List<String> findAllEmails();

    @Query("SELECT e FROM Employee e WHERE e.firstName = ?1")
    List<Employee> findByFirstName(String firstName);

    @Query("SELECT e FROM Employee e WHERE e.salary > ?1")
    List<Employee> findBySalaryGreaterThan(Double salary);

    @Query("SELECT AVG(e.salary) FROM Employee e")
    Double getAverageSalary();
}
