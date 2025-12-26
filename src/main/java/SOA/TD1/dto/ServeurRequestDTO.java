package SOA.TD1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "DTO pour créer ou renommer un serveur")
public class ServeurRequestDTO {
    
    @NotBlank(message = "Le nom du serveur est obligatoire")
    @Schema(description = "Nom du serveur", example = "Serveur1", required = true)
    @JsonProperty("nom")
    private String nom;

    // Constructeur par défaut nécessaire pour Jackson (désérialisation JSON)
    public ServeurRequestDTO() {
    }

    // Constructeur avec paramètre
    public ServeurRequestDTO(String nom) {
        this.nom = nom;
    }

    // Getter et setter nécessaires pour Jackson
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
