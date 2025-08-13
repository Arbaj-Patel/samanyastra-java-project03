package com.projects.Employees.Services;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

import com.projects.Employees.Models.Employee;
import com.projects.Employees.Models.Department;
import com.projects.Employees.Models.Skill;
import com.projects.Employees.Repository.EmpRepository;
import com.projects.Employees.Repository.SkillRepository;
import com.projects.Employees.Repository.DepartmentRepository;
import com.projects.Employees.DTO.DTO;
import com.projects.Employees.DTO.GetAllEmpDTO;
import com.projects.Employees.Exception.InvalideException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EmpService {

    @Autowired
    private EmpRepository empRepository;

    @Autowired
    private DepartmentRepository deptRepository;


    @Autowired
    private SkillRepository skillRepository;

    public List<GetAllEmpDTO> getallemployee() {
        List<Employee> allEmployees = empRepository.findAll();

        return allEmployees.stream().map(emp -> {
            String name = emp.getEmpName();
            String deptName = (emp.getDepartment() != null) ? emp.getDepartment().getDeptName() : null;
            Integer experience = Period.between(emp.getEmpDOJ(), LocalDate.now()).getYears();

            return new GetAllEmpDTO(name, deptName, experience);
        }).collect(Collectors.toList());
    }

    public Optional<Employee> getEmployeeById(Integer empId) {
        return empRepository.findById(empId);
    }

    public Employee createEmployee(DTO dto) {

        if (dto.getEmpName() == null || !dto.getEmpName().matches("^[a-zA-Z ]+$")) {
            throw new InvalideException("Name must contain only alphabets");
        }
        if (dto.getLocation() == null || dto.getLocation().trim().isEmpty()) {
            throw new InvalideException("Location cannot be empty");
        }
        if (dto.getPassword() == null || dto.getPassword().length() < 6) {
            throw new InvalideException("Password must be at least 6 characters long");
        }
        if (dto.getEmpDOJ() == null || dto.getEmpDOJ().isAfter(LocalDate.now())) {
            throw new InvalideException("Date of Joining must be in the past");
        }

        Optional<Department> deptOpt = deptRepository.findById(dto.getDepartmentId());
        if (deptOpt.isEmpty()) {
            throw new InvalideException("Department does not exist");
        }

        Employee employee = new Employee();
        employee.setEmpName(dto.getEmpName());
        employee.setLocation(dto.getLocation());
        employee.setPassword(dto.getPassword());
        employee.setDepartment(deptOpt.get());
        employee.setEmpDOJ(dto.getEmpDOJ());

        return empRepository.save(employee);
    }

    public void deleteEmployee(Integer empId) {
        Optional<Employee> optionalEmp = empRepository.findById(empId);
        if (!optionalEmp.isPresent()) {
            throw new InvalideException("Employee with ID " + empId + " not found");
        }

        Employee emp = optionalEmp.get();
        emp.setDeleted(true);
        empRepository.save(emp);
    }

    public Employee updateEmployee(DTO dto) {
        Optional<Employee> optionalEmp = empRepository.findById(dto.getEmpId());
        if (!optionalEmp.isPresent()) {
            throw new InvalideException("Employee with ID " + dto.getEmpId() + " not found");
        }

        Employee employee = optionalEmp.get();
        if (employee.isDeleted()) {
            throw new InvalideException("Cannot update. Employee with ID " + dto.getEmpId() + " is deleted.");
        }


        if (dto.getEmpName() == null || !dto.getEmpName().matches("^[a-zA-Z ]+$")) {
            throw new InvalideException("Name must contain only alphabets");
        }
        if (dto.getLocation() == null || dto.getLocation().trim().isEmpty()) {
            throw new InvalideException("Location cannot be empty");
        }
        if (dto.getPassword() == null || dto.getPassword().length() < 6) {
            throw new InvalideException("Password must be at least 6 characters long");
        }
        if (dto.getDepartmentId() == null) {
            throw new InvalideException("Invalid department");
        }
        if (dto.getEmpDOJ() == null || dto.getEmpDOJ().isAfter(LocalDate.now())) {
            throw new InvalideException("Date of Joining must be in the past");
        }

        Optional<Department> deptOpt = deptRepository.findById(dto.getDepartmentId());
        if (!deptOpt.isPresent()) {
            throw new InvalideException("Department does not exist");
        }

        employee.setEmpName(dto.getEmpName());
        employee.setLocation(dto.getLocation());
        employee.setPassword(dto.getPassword());
        employee.setDepartment(deptOpt.get());
        employee.setEmpDOJ(dto.getEmpDOJ());

        return empRepository.save(employee);
    }
    public Employee mapSkillsToEmployee(Integer empId, Set<String> skillNames) {

        Employee employee = empRepository.findById(empId)
                .orElseThrow(() -> new InvalideException("Employee with ID " + empId + " not found"));

        Set<Skill> skills = new HashSet<>();

        for (String skillName : skillNames) {
            Skill skill = skillRepository.findBySkillName(skillName)
                    .orElseGet(() -> {
                        Skill newSkill = new Skill(skillName);
                        return skillRepository.save(newSkill);
                    });
            skills.add(skill);
        }

        employee.setSkills(skills);

        return empRepository.save(employee);
    }

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public Skill createSkill(String skillName) {
        if (skillName == null || skillName.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill name cannot be empty");
        }

        if (skillRepository.existsBySkillName(skillName.trim())) {
            throw new IllegalArgumentException("Skill already exists");
        }

        Skill skill = new Skill(skillName.trim());
        return skillRepository.save(skill);
    }


    public ResponseEntity deleteSkill(Integer skillId) {
        Optional<Skill> skillOpt = skillRepository.findById(skillId);

        if (skillOpt.isEmpty()) {
            return new ResponseEntity<>("Skill ID " + skillId + " does not exist.",HttpStatus.NOT_FOUND);
        }

        Skill skill = skillOpt.get();

        if ("True".equals(skill.getDeleted())) {
            return new ResponseEntity<>("Skill ID " + skillId + " is already deleted.",HttpStatus.BAD_REQUEST);
        }


        skill.setDeleted(true);
        skillRepository.save(skill);

        return new ResponseEntity<>("Skill deleted",HttpStatus.OK);
    }

    public List<Department> getalldept(){
        return deptRepository.findAll();
    }

}
