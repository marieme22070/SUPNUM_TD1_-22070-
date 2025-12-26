package SOA.TD1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO pour les messages d'erreur")
public class ErrorResponseDTO {
    
    @Schema(description = "Message d'erreur", example = "Serveur avec l'ID 1 non trouvé")
    @JsonProperty("error")
    private String error;

    // Constructeur par défaut nécessaire pour Jackson
    public ErrorResponseDTO() {
    }

    // Constructeur avec paramètre
    public ErrorResponseDTO(String error) {
        this.error = error;
    }

    // Getter et setter nécessaires pour Jackson
    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
