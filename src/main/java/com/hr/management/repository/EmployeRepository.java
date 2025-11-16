package com.hr.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hr.management.entities.Employe;

public interface EmployeRepository extends JpaRepository<Employe, String>{
    
}
