package com.hr.management.entities;

import java.math.BigDecimal;

public class TrancheIrsa {
    private String tranche;
    private BigDecimal montant;

    public TrancheIrsa(String tranche, BigDecimal montant) {
        this.tranche = tranche;
        this.montant = montant;
    }

    public TrancheIrsa() {
    }

    public String getTranche() {
        return tranche;
    }

    public void setTranche(String tranche) {
        this.tranche = tranche;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

}
