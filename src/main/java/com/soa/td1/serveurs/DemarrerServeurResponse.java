package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "demarrerServeurResponse", propOrder = {
    "serveur"
})
public class DemarrerServeurResponse {

    @XmlElement(required = true)
    protected ServeurType serveur;

    public ServeurType getServeur() {
        return serveur;
    }

    public void setServeur(ServeurType value) {
        this.serveur = value;
    }
}
