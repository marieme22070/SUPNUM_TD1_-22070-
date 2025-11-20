package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getStatutResponse", propOrder = {
    "id",
    "statut",
    "statutTexte"
})
public class GetStatutResponse {

    @XmlElement(required = true)
    protected long id;

    @XmlElement(required = true)
    protected boolean statut;

    @XmlElement(required = true)
    protected String statutTexte;

    public long getId() {
        return id;
    }

    public void setId(long value) {
        this.id = value;
    }

    public boolean isStatut() {
        return statut;
    }

    public void setStatut(boolean value) {
        this.statut = value;
    }

    public String getStatutTexte() {
        return statutTexte;
    }

    public void setStatutTexte(String value) {
        this.statutTexte = value;
    }
}
