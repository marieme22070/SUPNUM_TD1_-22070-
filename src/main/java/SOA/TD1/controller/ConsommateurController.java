package SOA.TD1.controller;

import SOA.TD1.dto.*;
import SOA.TD1.service.ConsommateurService;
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
@RequestMapping("/api/consommateur/serveurs")
@Tag(name = "Service Consommateur - Gestion des Serveurs", 
     description = "API REST du service consommateur qui consomme les endpoints du middle-service pour gérer les serveurs")
public class ConsommateurController {

    @Autowired
    private ConsommateurService consommateurService;

    @Operation(
        summary = "Créer un nouveau serveur via le middle-service",
        description = "Crée un nouveau serveur en consommant l'endpoint REST du middle-service"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Serveur créé avec succès",
            content = @Content(schema = @Schema(implementation = ServeurResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Erreur lors de la création du serveur",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PostMapping
    public ResponseEntity<?> creerServeur(@Valid @RequestBody ServeurRequestDTO request) {
        try {
            ServeurResponseDTO serveur = consommateurService.creerServeur(request.getNom());
            return ResponseEntity.status(HttpStatus.CREATED).body(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }

    @Operation(
        summary = "Lister tous les serveurs via le middle-service",
        description = "Récupère la liste complète de tous les serveurs en consommant l'endpoint REST du middle-service"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des serveurs récupérée avec succès",
            content = @Content(schema = @Schema(implementation = ServeurResponseDTO.class))
        )
    })
    @GetMapping
    public ResponseEntity<List<ServeurResponseDTO>> listerTousLesServeurs() {
        try {
            List<ServeurResponseDTO> serveurs = consommateurService.listerServeurs();
            return ResponseEntity.ok(serveurs);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(
        summary = "Renommer un serveur via le middle-service",
        description = "Renomme un serveur en consommant l'endpoint REST du middle-service"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur renommé avec succès",
            content = @Content(schema = @Schema(implementation = ServeurResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Erreur lors du renommage",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PutMapping("/{id}/renommer")
    public ResponseEntity<?> renommerServeur(
            @Parameter(description = "Identifiant du serveur à renommer", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody ServeurRequestDTO request) {
        try {
            ServeurResponseDTO serveur = consommateurService.renommerServeur(id, request.getNom());
            return ResponseEntity.ok(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }

    @Operation(
        summary = "Récupérer le statut d'un serveur via le middle-service",
        description = "Récupère le statut d'un serveur en consommant l'endpoint REST du middle-service"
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
    public ResponseEntity<?> getStatut(
            @Parameter(description = "Identifiant du serveur", example = "1", required = true)
            @PathVariable Long id) {
        try {
            StatutResponseDTO statut = consommateurService.getStatut(id);
            return ResponseEntity.ok(statut);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }

    @Operation(
        summary = "Démarrer un serveur via le middle-service",
        description = "Démarre un serveur en consommant l'endpoint REST du middle-service"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur démarré avec succès",
            content = @Content(schema = @Schema(implementation = ServeurResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Erreur lors du démarrage",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PutMapping("/{id}/demarrer")
    public ResponseEntity<?> demarrerServeur(
            @Parameter(description = "Identifiant du serveur à démarrer", example = "1", required = true)
            @PathVariable Long id) {
        try {
            ServeurResponseDTO serveur = consommateurService.demarrerServeur(id);
            return ResponseEntity.ok(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }

    @Operation(
        summary = "Arrêter un serveur via le middle-service",
        description = "Arrête un serveur en consommant l'endpoint REST du middle-service"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur arrêté avec succès",
            content = @Content(schema = @Schema(implementation = ServeurResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Erreur lors de l'arrêt",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @PutMapping("/{id}/arreter")
    public ResponseEntity<?> arreterServeur(
            @Parameter(description = "Identifiant du serveur à arrêter", example = "1", required = true)
            @PathVariable Long id) {
        try {
            ServeurResponseDTO serveur = consommateurService.arreterServeur(id);
            return ResponseEntity.ok(serveur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }

    @Operation(
        summary = "Supprimer un serveur via le middle-service",
        description = "Supprime un serveur en consommant l'endpoint REST du middle-service"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Serveur supprimé avec succès",
            content = @Content(schema = @Schema(implementation = MessageResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Erreur lors de la suppression",
            content = @Content(schema = @Schema(implementation = ErrorResponseDTO.class))
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerServeur(
            @Parameter(description = "Identifiant du serveur à supprimer", example = "1", required = true)
            @PathVariable Long id) {
        try {
            MessageResponseDTO message = consommateurService.supprimerServeur(id);
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO(e.getMessage()));
        }
    }
}

