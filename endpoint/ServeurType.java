package SOA.TD1.endpoint;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

// Classe représentant un serveur dans les messages SOAP
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ServeurType", propOrder = {
        "id",
        "name",
        "ipAddress",
        "status"
})
public class ServeurType {

    private Long id;
    private String name;
    private String ipAddress;
    private Boolean status;

    public ServeurType() {
    }

    public ServeurType(Long id, String name, String ipAddress, Boolean status) {
        this.id = id;
        this.name = name;
        this.ipAddress = ipAddress;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
