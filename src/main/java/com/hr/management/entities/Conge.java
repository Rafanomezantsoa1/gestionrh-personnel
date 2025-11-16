package com.hr.management.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "conge")
public class Conge {

    @Id
    private String idConge;

    @ManyToOne
    @JoinColumn(name = "id_employe")
    private Employe employe;

    @ManyToOne
    @JoinColumn(name = "id_type_conge")
    private TypeConge typeConge;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    @OneToMany(mappedBy = "conge")
    private List<StatutConge> statutConges;

    public Conge() {
    }

    public Conge(String idConge, Employe employe, TypeConge typeConge, LocalDate dateDebut, LocalDate dateFin,
            List<StatutConge> statutConges) {
        this.idConge = idConge;
        this.employe = employe;
        this.typeConge = typeConge;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statutConges = statutConges;
    }

    public String getIdConge() {
        return idConge;
    }

    public void setIdConge(String idConge) {
        this.idConge = idConge;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public TypeConge getTypeConge() {
        return typeConge;
    }

    public void setTypeConge(TypeConge typeConge) {
        this.typeConge = typeConge;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public List<StatutConge> getStatutConges() {
        return statutConges;
    }

    public void setStatutConges(List<StatutConge> statutConges) {
        this.statutConges = statutConges;
    }

}
