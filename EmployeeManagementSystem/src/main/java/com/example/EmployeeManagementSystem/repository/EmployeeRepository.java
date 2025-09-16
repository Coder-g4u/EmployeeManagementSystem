package com.example.EmployeeManagementSystem.repository;
import com.example.EmployeeManagementSystem.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByNameContainingIgnoreCase(String name);
    List<Employee> findByDepartment(String department);
    List<Employee> findByRole(String role);
    boolean existsByEmail(String email);
}
