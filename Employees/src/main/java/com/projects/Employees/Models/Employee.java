package com.projects.Employees.Models;

import com.projects.Employees.Models.Skill;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer empId;

    private String empName;
    private String location;
    private String password;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "deptId", nullable = false)
    private Department department;

    private LocalDate empDOJ;
    private boolean isDeleted = false;
    private boolean isDisabled = false;

    @ManyToMany
    @JoinTable(
            name = "employeeSkillMapping",
            joinColumns = @JoinColumn(name = "employeeId"),
            inverseJoinColumns = @JoinColumn(name = "skillId")
    )
    private Set<Skill> skills = new HashSet<>();

    public Employee() {}

    public Employee(String empName, String location, String password, Department department, LocalDate empDOJ, boolean isDeleted, boolean isDisabled) {
        this.empName = empName;
        this.location = location;
        this.password = password;
        this.department = department;
        this.empDOJ = empDOJ;
        this.isDeleted = isDeleted;
        this.isDisabled = isDisabled;
    }

    public Integer getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public LocalDate getEmpDOJ() {
        return empDOJ;
    }

    public void setEmpDOJ(LocalDate empDOJ) {
        this.empDOJ = empDOJ;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public boolean isDisabled() {
        return isDisabled;
    }

    public void setDisabled(boolean disabled) {
        isDisabled = disabled;
    }

    public Set<Skill> getSkills() {
        return skills;
    }

    public void setSkills(Set<Skill> skills) {
        this.skills = skills;
    }
}
