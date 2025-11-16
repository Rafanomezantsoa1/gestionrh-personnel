package com.hr.management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hr.management.entities.Salaire;

public interface SalaireRepository extends JpaRepository<Salaire, Integer>{
    @Query("SELECT s FROM Salaire s WHERE s.poste.idPoste = :idPoste")
    Optional<Salaire> findByPosteId(@Param("idPoste") String idPoste);
}
