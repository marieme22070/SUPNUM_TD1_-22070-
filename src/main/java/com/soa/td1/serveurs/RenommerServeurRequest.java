package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "renommerServeurRequest", propOrder = {
    "id",
    "nouveauNom"
})
public class RenommerServeurRequest {

    @XmlElement(required = true)
    protected long id;

    @XmlElement(required = true)
    protected String nouveauNom;

    public long getId() {
        return id;
    }

    public void setId(long value) {
        this.id = value;
    }

    public String getNouveauNom() {
        return nouveauNom;
    }

    public void setNouveauNom(String value) {
        this.nouveauNom = value;
    }
}
