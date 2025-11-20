package SOA.TD1.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO pour créer ou renommer un serveur")
public class ServeurRequestDTO {
    
    @NotBlank(message = "Le nom du serveur est obligatoire")
    @Schema(description = "Nom du serveur", example = "Serveur1", required = true)
    private String nom;
}
