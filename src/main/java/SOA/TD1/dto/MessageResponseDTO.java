package SOA.TD1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO pour les messages de réponse")
public class MessageResponseDTO {
    
    @Schema(description = "Message de réponse", example = "Serveur supprimé avec succès")
    @JsonProperty("message")
    private String message;

    // Constructeur par défaut nécessaire pour Jackson
    public MessageResponseDTO() {
    }

    // Constructeur avec paramètre
    public MessageResponseDTO(String message) {
        this.message = message;
    }

    // Getter et setter nécessaires pour Jackson
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
