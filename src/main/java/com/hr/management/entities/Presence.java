package com.hr.management.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "presence")
public class Presence {

    @Id
    private String idPresence;

    @ManyToOne
    @JoinColumn(name = "id_employe")
    private Employe employe;

    private String mouvement;
    private LocalDateTime date;

    public Presence(String idPresence, Employe employe, String mouvement, LocalDateTime date) {
        this.idPresence = idPresence;
        this.employe = employe;
        this.mouvement = mouvement;
        this.date = date;
    }
    public Presence() {
    }

    public String getIdPresence() {
        return idPresence;
    }

    public void setIdPresence(String idPresence) {
        this.idPresence = idPresence;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public String getMouvement() {
        return mouvement;
    }

    public void setMouvement(String mouvement) {
        this.mouvement = mouvement;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

}
