package SOA.TD1.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO pour les messages d'erreur")
public class ErrorResponseDTO {
    
    @Schema(description = "Message d'erreur", example = "Serveur avec l'ID 1 non trouvé")
    private String error;
}
