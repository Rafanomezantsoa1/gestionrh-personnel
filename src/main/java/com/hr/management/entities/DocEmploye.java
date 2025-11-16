package com.hr.management.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "doc_employe")
public class DocEmploye {

    public DocEmploye(String idDocEmploye, String imagePath, Employe employe) {
        this.idDocEmploye = idDocEmploye;
        this.imagePath = imagePath;
        this.employe = employe;
    }

    @Id
    private String idDocEmploye;

    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "id_employe")
    private Employe employe;

    public DocEmploye() {
    }
    public String getIdDocEmploye() {
        return idDocEmploye;
    }

    public void setIdDocEmploye(String idDocEmploye) {
        this.idDocEmploye = idDocEmploye;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

}
