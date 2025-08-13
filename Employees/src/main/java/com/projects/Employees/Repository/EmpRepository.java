package com.projects.Employees.Repository;

import com.projects.Employees.Models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


  @Repository
  public interface EmpRepository extends JpaRepository<Employee,Integer> {

 }

