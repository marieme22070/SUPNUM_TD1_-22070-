package SOA.TD1.controller;

import SOA.TD1.dto.*;
import SOA.TD1.service.SoapClientService;
import com.soa.td1.serveurs.GetStatutResponse;
import com.soa.td1.serveurs.ServeurType;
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
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/middle/serveurs")
@Tag(name = "Middle-Service - Gestion des Serveurs", 
     description = "API REST du middle-service qui consomme les endpoints SOAP pour gérer les serveurs")
public class MiddleServiceController {

    @Autowired
    private SoapClientService soapClientService;

    // Méthode helper pour convertir ServeurType (SOAP) en DTO
    private ServeurResponseDTO convertToDTO(ServeurType serveurType) {
        return new ServeurResponseDTO(
            serveurType.getId(),
            serveurType.getNom(),
            serveurType.isStatut()
        );
    }

    @Operation(
        summary = "Créer un nouveau serveur via SOAP",
        description = "Crée un nouveau serveur en consommant l'endpoint SOAP creerServeur"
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
            ServeurType serveur = soapClientService.creerServeur(request.getNom());
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(serveur));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO("Erreur lors de la création du serveur: " + e.getMessage()));
        }
    }

    @Operation(
        summary = "Lister tous les serveurs via SOAP",
        description = "Récupère la liste complète de tous les serveurs en consommant l'endpoint SOAP listerServeurs"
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
            List<ServeurType> serveurs = soapClientService.listerServeurs();
            List<ServeurResponseDTO> dtos = serveurs.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
            return ResponseEntity.ok(dtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(
        summary = "Renommer un serveur via SOAP",
        description = "Renomme un serveur en consommant l'endpoint SOAP renommerServeur"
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
            ServeurType serveur = soapClientService.renommerServeur(id, request.getNom());
            return ResponseEntity.ok(convertToDTO(serveur));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO("Erreur lors du renommage: " + e.getMessage()));
        }
    }

    @Operation(
        summary = "Récupérer le statut d'un serveur via SOAP",
        description = "Récupère le statut d'un serveur en consommant l'endpoint SOAP getStatut"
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
            GetStatutResponse response = soapClientService.getStatut(id);
            StatutResponseDTO dto = new StatutResponseDTO();
            dto.setId(response.getId());
            dto.setStatut(response.isStatut());
            dto.setStatutTexte(response.getStatutTexte());
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO("Erreur lors de la récupération du statut: " + e.getMessage()));
        }
    }

    @Operation(
        summary = "Démarrer un serveur via SOAP",
        description = "Démarre un serveur en consommant l'endpoint SOAP demarrerServeur"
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
            ServeurType serveur = soapClientService.demarrerServeur(id);
            return ResponseEntity.ok(convertToDTO(serveur));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO("Erreur lors du démarrage: " + e.getMessage()));
        }
    }

    @Operation(
        summary = "Arrêter un serveur via SOAP",
        description = "Arrête un serveur en consommant l'endpoint SOAP arreterServeur"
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
            ServeurType serveur = soapClientService.arreterServeur(id);
            return ResponseEntity.ok(convertToDTO(serveur));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO("Erreur lors de l'arrêt: " + e.getMessage()));
        }
    }

    @Operation(
        summary = "Supprimer un serveur via SOAP",
        description = "Supprime un serveur en consommant l'endpoint SOAP supprimerServeur"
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
            String message = soapClientService.supprimerServeur(id);
            return ResponseEntity.ok(new MessageResponseDTO(message));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponseDTO("Erreur lors de la suppression: " + e.getMessage()));
        }
    }
}

