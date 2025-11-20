package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "creerServeurRequest", propOrder = {
    "nom"
})
public class CreerServeurRequest {

    @XmlElement(required = true)
    protected String nom;

    public String getNom() {
        return nom;
    }

    public void setNom(String value) {
        this.nom = value;
    }
}
