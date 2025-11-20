package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "serveur", propOrder = {
    "id",
    "nom",
    "statut"
})
public class ServeurType {

    @XmlElement(required = true)
    protected long id;

    @XmlElement(required = true)
    protected String nom;

    @XmlElement(required = true)
    protected boolean statut;

    public long getId() {
        return id;
    }

    public void setId(long value) {
        this.id = value;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String value) {
        this.nom = value;
    }

    public boolean isStatut() {
        return statut;
    }

    public void setStatut(boolean value) {
        this.statut = value;
    }
}
