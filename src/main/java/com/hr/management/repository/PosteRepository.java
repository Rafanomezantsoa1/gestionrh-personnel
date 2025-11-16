package com.hr.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hr.management.entities.Poste;

public interface PosteRepository extends JpaRepository<Poste, Integer>{
    
}
