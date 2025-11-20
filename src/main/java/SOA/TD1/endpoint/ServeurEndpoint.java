package SOA.TD1.endpoint;

import SOA.TD1.model.Serveur;
import SOA.TD1.service.ServeurService;
import jakarta.xml.bind.JAXBElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.soa.td1.serveurs.*;

import javax.xml.namespace.QName;
import java.util.List;

@Endpoint
public class ServeurEndpoint {

    private static final String NAMESPACE_URI = "http://soa.td1.com/serveurs";

    @Autowired
    private ServeurService serveurService;

    // Méthode helper pour convertir Serveur en type SOAP
    private ServeurType convertToServeurType(Serveur serveur) {
        ServeurType serveurType = new ServeurType();
        serveurType.setId(serveur.getId());
        serveurType.setNom(serveur.getNom());
        serveurType.setStatut(serveur.getStatut());
        return serveurType;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "creerServeurRequest")
    @ResponsePayload
    public JAXBElement<CreerServeurResponse> creerServeur(@RequestPayload JAXBElement<CreerServeurRequest> request) {
        CreerServeurRequest creerRequest = request.getValue();
        CreerServeurResponse response = new CreerServeurResponse();
        
        try {
            Serveur serveur = serveurService.creerServeur(creerRequest.getNom());
            response.setServeur(convertToServeurType(serveur));
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors de la création du serveur: " + e.getMessage());
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "creerServeurResponse"), 
            CreerServeurResponse.class, response);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listerServeursRequest")
    @ResponsePayload
    public JAXBElement<ListerServeursResponse> listerServeurs(@RequestPayload JAXBElement<ListerServeursRequest> request) {
        ListerServeursResponse response = new ListerServeursResponse();
        
        List<Serveur> serveurs = serveurService.listerTousLesServeurs();
        for (Serveur serveur : serveurs) {
            response.getServeur().add(convertToServeurType(serveur));
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "listerServeursResponse"), 
            ListerServeursResponse.class, response);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renommerServeurRequest")
    @ResponsePayload
    public JAXBElement<RenommerServeurResponse> renommerServeur(@RequestPayload JAXBElement<RenommerServeurRequest> request) {
        RenommerServeurRequest renommerRequest = request.getValue();
        RenommerServeurResponse response = new RenommerServeurResponse();
        
        try {
            Serveur serveur = serveurService.renommerServeur(renommerRequest.getId(), renommerRequest.getNouveauNom());
            response.setServeur(convertToServeurType(serveur));
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors du renommage: " + e.getMessage());
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "renommerServeurResponse"), 
            RenommerServeurResponse.class, response);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getStatutRequest")
    @ResponsePayload
    public JAXBElement<GetStatutResponse> getStatut(@RequestPayload JAXBElement<GetStatutRequest> request) {
        GetStatutRequest statutRequest = request.getValue();
        GetStatutResponse response = new GetStatutResponse();
        
        try {
            Boolean statut = serveurService.getStatutServeur(statutRequest.getId());
            response.setId(statutRequest.getId());
            response.setStatut(statut);
            response.setStatutTexte(statut ? "Démarré" : "Arrêté");
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors de la récupération du statut: " + e.getMessage());
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "getStatutResponse"), 
            GetStatutResponse.class, response);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "demarrerServeurRequest")
    @ResponsePayload
    public JAXBElement<DemarrerServeurResponse> demarrerServeur(@RequestPayload JAXBElement<DemarrerServeurRequest> request) {
        DemarrerServeurRequest demarrerRequest = request.getValue();
        DemarrerServeurResponse response = new DemarrerServeurResponse();
        
        try {
            Serveur serveur = serveurService.demarrerServeur(demarrerRequest.getId());
            response.setServeur(convertToServeurType(serveur));
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors du démarrage: " + e.getMessage());
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "demarrerServeurResponse"), 
            DemarrerServeurResponse.class, response);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "arreterServeurRequest")
    @ResponsePayload
    public JAXBElement<ArreterServeurResponse> arreterServeur(@RequestPayload JAXBElement<ArreterServeurRequest> request) {
        ArreterServeurRequest arreterRequest = request.getValue();
        ArreterServeurResponse response = new ArreterServeurResponse();
        
        try {
            Serveur serveur = serveurService.arreterServeur(arreterRequest.getId());
            response.setServeur(convertToServeurType(serveur));
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors de l'arrêt: " + e.getMessage());
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "arreterServeurResponse"), 
            ArreterServeurResponse.class, response);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "supprimerServeurRequest")
    @ResponsePayload
    public JAXBElement<SupprimerServeurResponse> supprimerServeur(@RequestPayload JAXBElement<SupprimerServeurRequest> request) {
        SupprimerServeurRequest supprimerRequest = request.getValue();
        SupprimerServeurResponse response = new SupprimerServeurResponse();
        
        try {
            serveurService.supprimerServeur(supprimerRequest.getId());
            response.setMessage("Serveur supprimé avec succès");
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors de la suppression: " + e.getMessage());
        }
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "supprimerServeurResponse"), 
            SupprimerServeurResponse.class, response);
    }
}
