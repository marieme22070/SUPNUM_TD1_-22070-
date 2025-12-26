package SOA.TD1.controller;

import SOA.TD1.dto.*;
import SOA.TD1.model.Serveur;
import SOA.TD1.service.ServeurService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/serveurs")
@Tag(name = "Gestion des Serveurs", description = "API pour gérer les serveurs (création, consultation, modification, démarrage/arrêt, suppression)")
public class ServeurController {
    
    @Autowired
    private ServeurService serveurService;
    
    @Operation(
        summary = "Créer un nouveau serveur",
        description = "Crée un nouveau serveur avec le nom fourni. Le serveur est créé avec le statut 'arrêté' (false)."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Serveur créé avec succès",
            content = @Content(schema = @Schema(implementation = Serveur.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Erreur de validation ou serveur déjà existant",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PostMapping
    public ResponseEntity<?> creerServeur(@Valid @RequestBody ServeurRequestDTO request) {
        try {
            Serveur serveur = serveurService.creerServeur(request.getNom());
            return ResponseEntity.status(HttpStatus.CREATED).body(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Lister tous les serveurs",
        description = "Récupère la liste complète de tous les serveurs enregistrés dans la base de données."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des serveurs récupérée avec succès",
            content = @Content(schema = @Schema(implementation = Serveur.class))
        )
    })
    @GetMapping
    public ResponseEntity<?> listerTousLesServeurs() {
        try {
            List<Serveur> serveurs = serveurService.listerTousLesServeurs();
            return ResponseEntity.ok(serveurs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponseDTO("Erreur lors de la récupération des serveurs: " + e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Renommer un serveur",
        description = "Modifie le nom d'un serveur existant. Le nouveau nom doit être unique."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur renommé avec succès",
            content = @Content(schema = @Schema(implementation = Serveur.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Serveur non trouvé ou nom déjà utilisé",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PutMapping("/{id}/renommer")
    public ResponseEntity<?> renommerServeur(
            @Parameter(description = "Identifiant du serveur à renommer", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody ServeurRequestDTO request) {
        try {
            Serveur serveur = serveurService.renommerServeur(id, request.getNom());
            return ResponseEntity.ok(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Récupérer le statut d'un serveur",
        description = "Retourne le statut actuel d'un serveur (démarré/arrêté)."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statut récupéré avec succès",
            content = @Content(schema = @Schema(implementation = StatutResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Serveur non trouvé",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @GetMapping("/{id}/statut")
    public ResponseEntity<?> getStatutServeur(
            @Parameter(description = "Identifiant du serveur", example = "1", required = true)
            @PathVariable Long id) {
        try {
            Boolean statut = serveurService.getStatutServeur(id);
            StatutResponseDTO response = new StatutResponseDTO(id, statut, statut ? "Démarré" : "Arrêté");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Démarrer un serveur",
        description = "Met le statut d'un serveur à 'démarré' (true). Un serveur démarré ne peut pas être supprimé."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur démarré avec succès",
            content = @Content(schema = @Schema(implementation = Serveur.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Serveur non trouvé",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PutMapping("/{id}/demarrer")
    public ResponseEntity<?> demarrerServeur(
            @Parameter(description = "Identifiant du serveur à démarrer", example = "1", required = true)
            @PathVariable Long id) {
        try {
            Serveur serveur = serveurService.demarrerServeur(id);
            return ResponseEntity.ok(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Arrêter un serveur",
        description = "Met le statut d'un serveur à 'arrêté' (false). Un serveur arrêté peut être supprimé."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur arrêté avec succès",
            content = @Content(schema = @Schema(implementation = Serveur.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Serveur non trouvé",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PutMapping("/{id}/arreter")
    public ResponseEntity<?> arreterServeur(
            @Parameter(description = "Identifiant du serveur à arrêter", example = "1", required = true)
            @PathVariable Long id) {
        try {
            Serveur serveur = serveurService.arreterServeur(id);
            return ResponseEntity.ok(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Supprimer un serveur",
        description = "Supprime un serveur de la base de données. Cette opération n'est possible que si le serveur est arrêté (statut = false)."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur supprimé avec succès",
            content = @Content(schema = @Schema(implementation = MessageResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Serveur non trouvé ou serveur en cours d'exécution",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerServeur(
            @Parameter(description = "Identifiant du serveur à supprimer", example = "1", required = true)
            @PathVariable Long id) {
        try {
            serveurService.supprimerServeur(id);
            return ResponseEntity.ok(new MessageResponseDTO("Serveur supprimé avec succès"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
}
