package com.projects.Employees.DTO;

import java.time.LocalDate;
import java.util.Set;

import com.projects.Employees.Models.Skill;

public class DTO {

    private Integer empId;
    private String empName;
    private String location;
    private String password;


    private Integer departmentId;


    private LocalDate empDOJ;
    private boolean isDeleted = false;
    private boolean isDisabled = false;
    private Integer experience;


    private Set<Skill> skill;

    public DTO() {
    }

    public DTO(Integer empId,String empName, String location, String password, Integer departmentId,
               LocalDate empDOJ, boolean deleted, boolean disabled, Integer experience,Set<Skill> skills) {
        this.empId=empId;
        this.empName = empName;
        this.location = location;
        this.password = password;
        this.departmentId = departmentId;
        this.empDOJ = empDOJ;
        this.isDeleted = deleted;
        this.isDisabled = disabled;
        this.experience = experience;
        this.skill=skills;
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

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartment(Integer departmentId) {
        this.departmentId = departmentId;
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

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public Set<Skill> getSkill() {
        return skill;
    }

    public void setSkill(Set<Skill> skill) {
        this.skill = skill;
    }
}
