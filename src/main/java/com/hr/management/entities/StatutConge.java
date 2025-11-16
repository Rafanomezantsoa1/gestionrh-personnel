package com.hr.management.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "statut_conge")
public class StatutConge {

    @Id
    private String idStatutConge;

    @ManyToOne
    @JoinColumn(name = "id_conge")
    private Conge conge;

    @ManyToOne
    @JoinColumn(name = "id_statut")
    private Statut statut;

    private LocalDate dateStatut;

    public StatutConge(String idStatutConge, Conge conge, Statut statut, LocalDate dateStatut) {
        this.idStatutConge = idStatutConge;
        this.conge = conge;
        this.statut = statut;
        this.dateStatut = dateStatut;
    }

    public StatutConge(){
    }

    public String getIdStatutConge() {
        return idStatutConge;
    }

    public void setIdStatutConge(String idStatutConge) {
        this.idStatutConge = idStatutConge;
    }

    public Conge getConge() {
        return conge;
    }

    public void setConge(Conge conge) {
        this.conge = conge;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public LocalDate getDateStatut() {
        return dateStatut;
    }

    public void setDateStatut(LocalDate dateStatut) {
        this.dateStatut = dateStatut;
    }

}
