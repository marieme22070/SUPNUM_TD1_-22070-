package SOA.TD1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO pour la réponse du statut d'un serveur")
public class StatutResponseDTO {
    
    @Schema(description = "Identifiant du serveur", example = "1")
    @JsonProperty("id")
    private Long id;
    
    @Schema(description = "Statut du serveur (true = démarré, false = arrêté)", example = "false")
    @JsonProperty("statut")
    private Boolean statut;
    
    @Schema(description = "Statut en texte lisible", example = "Arrêté")
    @JsonProperty("statutTexte")
    private String statutTexte;

    // Constructeur par défaut nécessaire pour Jackson
    public StatutResponseDTO() {
    }

    // Constructeur avec tous les paramètres
    public StatutResponseDTO(Long id, Boolean statut, String statutTexte) {
        this.id = id;
        this.statut = statut;
        this.statutTexte = statutTexte;
    }

    // Getters et setters nécessaires pour Jackson
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public String getStatutTexte() {
        return statutTexte;
    }

    public void setStatutTexte(String statutTexte) {
        this.statutTexte = statutTexte;
    }
}
