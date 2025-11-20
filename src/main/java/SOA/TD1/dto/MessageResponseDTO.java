package SOA.TD1.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO pour les messages de réponse")
public class MessageResponseDTO {
    
    @Schema(description = "Message de réponse", example = "Serveur supprimé avec succès")
    private String message;
}
