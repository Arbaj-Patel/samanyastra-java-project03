package com.projects.Employees.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.projects.Employees.DTO.DTO;
import com.projects.Employees.DTO.GetAllEmpDTO;
import com.projects.Employees.Services.EmpService;
import com.projects.Employees.Models.Employee;
import com.projects.Employees.Models.Skill;
import com.projects.Employees.Models.Department;
import com.projects.Employees.Exception.InvalideException;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
public class EmpController {

    @Autowired
   private EmpService  empService;


    @GetMapping("/getallemployee")
    public ResponseEntity<List<GetAllEmpDTO>> getallemployee(){

        List<GetAllEmpDTO> allEmp = empService.getallemployee();
        return new ResponseEntity<>(allEmp,HttpStatus.OK);
    }


    @GetMapping("/getprofile/{empId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity getEmployeeProfile(@PathVariable Integer empId) {
        Optional<Employee> employee = empService.getEmployeeById(empId);

        if (employee.isEmpty()) {
            throw new InvalideException("Enter valid  empID");
        }
        Employee emp = employee.get();

        int experience = Period.between(emp.getEmpDOJ(), LocalDate.now()).getYears();

        DTO dto = new DTO(
                empId,
                emp.getEmpName(),
                emp.getLocation(),
                emp.getPassword(),
                emp.getDepartment().getDeptId(),
                emp.getEmpDOJ(),
                emp.isDeleted(),
                emp.isDisabled(),
                experience,
                emp.getSkills()
        );

        return ResponseEntity.ok(dto);
    }

    @PostMapping("/createemployee")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity createEmployee(@RequestBody DTO dto) {
        try {
            Employee createdEmployee = empService.createEmployee(dto);
            return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
        } catch (InvalideException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/deleteemployee/{empId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer empId) {
        try {
            empService.deleteEmployee(empId);
            return new ResponseEntity<>("User Deleted",HttpStatus.OK);
        } catch (InvalideException e) {
            return new ResponseEntity<>("empId does not exist",HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/updateemployee")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateEmployee(@RequestBody DTO dto) {
        try {
            Employee updatedEmployee = empService.updateEmployee(dto);
            return ResponseEntity.ok(updatedEmployee);
        } catch (InvalideException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


    @PostMapping("/mapskills/{empId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity mapSkillsToEmployee(
            @PathVariable Integer empId,
            @RequestBody Set<String> skillNames) {

        try {
            Employee updatedEmployee = empService.mapSkillsToEmployee(empId, skillNames);
            return ResponseEntity.ok(updatedEmployee);
        } catch (InvalideException e) {
            return new ResponseEntity<>("Invalid ID",HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/getallskills")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<Skill>> getAllSkills() {
        List<Skill> skills = empService.getAllSkills();
        return new ResponseEntity<>(skills, HttpStatus.OK);
    }

    @PostMapping("/createskill")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createSkill(@RequestBody Skill skillRequest) {
        try {
            Skill createdSkill = empService.createSkill(skillRequest.getSkillName());
            return new ResponseEntity<>(createdSkill,HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/deleteskill/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity deleteSkill(@PathVariable Integer id) {
        return empService.deleteSkill(id);
    }

    @GetMapping("/getalldept")
    @PreAuthorize("hashRole('ADMIN','USER')")
    public ResponseEntity<List<Department>> getalldept(){
        return new ResponseEntity<>(empService.getalldept(),HttpStatus.OK);
    }

}
