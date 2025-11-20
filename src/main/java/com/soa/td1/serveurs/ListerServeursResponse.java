package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "listerServeursResponse", propOrder = {
    "serveur"
})
public class ListerServeursResponse {

    @XmlElement(nillable = true)
    protected List<ServeurType> serveur;

    public List<ServeurType> getServeur() {
        if (serveur == null) {
            serveur = new ArrayList<ServeurType>();
        }
        return this.serveur;
    }
}
