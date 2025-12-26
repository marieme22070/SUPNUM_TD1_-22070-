package SOA.TD1.service;

import SOA.TD1.dto.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ConsommateurService {

    @Value("${middle.service.url:http://localhost:8080/api/middle/serveurs}")
    private String middleServiceUrl;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Créer un serveur via le middle-service
     */
    public ServeurResponseDTO creerServeur(String nom) {
        try {
            String url = middleServiceUrl;
            ServeurRequestDTO request = new ServeurRequestDTO(nom);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<ServeurRequestDTO> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<ServeurResponseDTO> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                ServeurResponseDTO.class
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Lister tous les serveurs via le middle-service
     */
    public List<ServeurResponseDTO> listerServeurs() {
        try {
            String url = middleServiceUrl;
            
            ResponseEntity<List<ServeurResponseDTO>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ServeurResponseDTO>>() {}
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Renommer un serveur via le middle-service
     */
    public ServeurResponseDTO renommerServeur(Long id, String nouveauNom) {
        try {
            String url = middleServiceUrl + "/" + id + "/renommer";
            ServeurRequestDTO request = new ServeurRequestDTO(nouveauNom);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<ServeurRequestDTO> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<ServeurResponseDTO> response = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                entity,
                ServeurResponseDTO.class
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Récupérer le statut d'un serveur via le middle-service
     */
    public StatutResponseDTO getStatut(Long id) {
        try {
            String url = middleServiceUrl + "/" + id + "/statut";
            
            ResponseEntity<StatutResponseDTO> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                StatutResponseDTO.class
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Démarrer un serveur via le middle-service
     */
    public ServeurResponseDTO demarrerServeur(Long id) {
        try {
            String url = middleServiceUrl + "/" + id + "/demarrer";
            
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<Void> entity = new HttpEntity<>(headers);
            
            ResponseEntity<ServeurResponseDTO> response = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                entity,
                ServeurResponseDTO.class
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Arrêter un serveur via le middle-service
     */
    public ServeurResponseDTO arreterServeur(Long id) {
        try {
            String url = middleServiceUrl + "/" + id + "/arreter";
            
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<Void> entity = new HttpEntity<>(headers);
            
            ResponseEntity<ServeurResponseDTO> response = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                entity,
                ServeurResponseDTO.class
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Supprimer un serveur via le middle-service
     */
    public MessageResponseDTO supprimerServeur(Long id) {
        try {
            String url = middleServiceUrl + "/" + id;
            
            ResponseEntity<MessageResponseDTO> response = restTemplate.exchange(
                url,
                HttpMethod.DELETE,
                null,
                MessageResponseDTO.class
            );
            
            return response.getBody();
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            ErrorResponseDTO errorResponse = parseErrorResponse(e.getResponseBodyAsString());
            throw new RuntimeException(errorResponse.getError(), e);
        } catch (RestClientException e) {
            throw new RuntimeException("Erreur de communication avec le middle-service: " + e.getMessage(), e);
        }
    }

    /**
     * Parser la réponse d'erreur JSON
     */
    private ErrorResponseDTO parseErrorResponse(String errorBody) {
        try {
            if (errorBody != null && !errorBody.isEmpty()) {
                return objectMapper.readValue(errorBody, ErrorResponseDTO.class);
            }
            return new ErrorResponseDTO("Erreur inconnue");
        } catch (Exception e) {
            return new ErrorResponseDTO("Erreur lors du parsing: " + errorBody);
        }
    }
}

