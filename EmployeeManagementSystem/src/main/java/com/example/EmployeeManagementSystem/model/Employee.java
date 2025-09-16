package com.example.EmployeeManagementSystem.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Role is required")
    private String role;

    @NotBlank(message = "Department is required")
    private String department;

    @Positive(message = "Salary must be greater than 0")
    private Double salary;

    // Getters & Setters
    public  void setId(Long id){
        this.id=id;
    }
    public  void setName(String name){
        this.name=name;
    }
    public  void setEmail(String email){
        this.email=email;
    }
    public void setRole(String role){
        this.role=role;
    }
    public void setDepartment(String department){
        this.department=department;
    }
    public void setSalary(Double salary){
        this.salary=salary;
    }
    public String getEmail(){
        return email;
    }
    public String getName(){
        return name;
    }
    public String getRole(){
        return role;
    }
    public String getDepartment(){
        return department;
    }
    public Long getId(){
        return id;
    }
    public Double getSalary()
    {
        return salary;
    }
}

