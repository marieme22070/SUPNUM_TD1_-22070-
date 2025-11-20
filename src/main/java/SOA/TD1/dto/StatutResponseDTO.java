package SOA.TD1.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO pour la réponse du statut d'un serveur")
public class StatutResponseDTO {
    
    @Schema(description = "Identifiant du serveur", example = "1")
    private Long id;
    
    @Schema(description = "Statut du serveur (true = démarré, false = arrêté)", example = "false")
    private Boolean statut;
    
    @Schema(description = "Statut en texte lisible", example = "Arrêté")
    private String statutTexte;
}
