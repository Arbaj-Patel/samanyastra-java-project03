package com.projects.Employees.DTO;

import java.util.List;

public class GetAllEmpDTO {

    private String empName;
    private String departmentName;
    private Integer experience;

    public GetAllEmpDTO(String empName, String departmentName, Integer experience) {
        this.empName = empName;
        this.departmentName = departmentName;
        this.experience = experience;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

}
