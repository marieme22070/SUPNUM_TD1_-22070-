package com.soa.td1.serveurs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "supprimerServeurRequest", propOrder = {
    "id"
})
public class SupprimerServeurRequest {

    @XmlElement(required = true)
    protected long id;

    public long getId() {
        return id;
    }

    public void setId(long value) {
        this.id = value;
    }
}
