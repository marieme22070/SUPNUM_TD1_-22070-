package SOA.TD1.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Réponse contenant les informations d'un serveur")
public class ServeurResponseDTO {
    
    @Schema(description = "Identifiant du serveur", example = "1")
    private Long id;
    
    @Schema(description = "Nom du serveur", example = "Serveur-1")
    private String nom;
    
    @Schema(description = "Statut du serveur (true = démarré, false = arrêté)", example = "false")
    private Boolean statut;

    public ServeurResponseDTO() {
    }

    public ServeurResponseDTO(Long id, String nom, Boolean statut) {
        this.id = id;
        this.nom = nom;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }
}

