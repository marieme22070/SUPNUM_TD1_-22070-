package SOA.TD1.service;

import com.soa.td1.serveurs.*;
import jakarta.xml.bind.JAXBElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.WebServiceClientException;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.client.SoapFaultClientException;

import java.util.List;

@Service
public class SoapClientService {

    private final ObjectFactory objectFactory = new ObjectFactory();

    @Autowired
    private WebServiceTemplate webServiceTemplate;

    public ServeurType creerServeur(String nom) {
        try {
            CreerServeurRequest request = objectFactory.createCreerServeurRequest();
            request.setNom(nom);

            JAXBElement<CreerServeurRequest> requestElement = objectFactory.createCreerServeurRequest(request);
            JAXBElement<CreerServeurResponse> response = (JAXBElement<CreerServeurResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue().getServeur();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors de la création du serveur: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }

    public List<ServeurType> listerServeurs() {
        try {
            ListerServeursRequest request = objectFactory.createListerServeursRequest();
            JAXBElement<ListerServeursRequest> requestElement = objectFactory.createListerServeursRequest(request);
            
            JAXBElement<ListerServeursResponse> response = (JAXBElement<ListerServeursResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue().getServeur();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors de la récupération des serveurs: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }

    public ServeurType renommerServeur(Long id, String nouveauNom) {
        try {
            RenommerServeurRequest request = objectFactory.createRenommerServeurRequest();
            request.setId(id);
            request.setNouveauNom(nouveauNom);

            JAXBElement<RenommerServeurRequest> requestElement = objectFactory.createRenommerServeurRequest(request);
            JAXBElement<RenommerServeurResponse> response = (JAXBElement<RenommerServeurResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue().getServeur();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors du renommage: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }

    public GetStatutResponse getStatut(Long id) {
        try {
            GetStatutRequest request = objectFactory.createGetStatutRequest();
            request.setId(id);

            JAXBElement<GetStatutRequest> requestElement = objectFactory.createGetStatutRequest(request);
            JAXBElement<GetStatutResponse> response = (JAXBElement<GetStatutResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors de la récupération du statut: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }

    public ServeurType demarrerServeur(Long id) {
        try {
            DemarrerServeurRequest request = objectFactory.createDemarrerServeurRequest();
            request.setId(id);

            JAXBElement<DemarrerServeurRequest> requestElement = objectFactory.createDemarrerServeurRequest(request);
            JAXBElement<DemarrerServeurResponse> response = (JAXBElement<DemarrerServeurResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue().getServeur();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors du démarrage: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }

    public ServeurType arreterServeur(Long id) {
        try {
            ArreterServeurRequest request = objectFactory.createArreterServeurRequest();
            request.setId(id);

            JAXBElement<ArreterServeurRequest> requestElement = objectFactory.createArreterServeurRequest(request);
            JAXBElement<ArreterServeurResponse> response = (JAXBElement<ArreterServeurResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue().getServeur();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors de l'arrêt: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }

    public String supprimerServeur(Long id) {
        try {
            SupprimerServeurRequest request = objectFactory.createSupprimerServeurRequest();
            request.setId(id);

            JAXBElement<SupprimerServeurRequest> requestElement = objectFactory.createSupprimerServeurRequest(request);
            JAXBElement<SupprimerServeurResponse> response = (JAXBElement<SupprimerServeurResponse>) 
                webServiceTemplate.marshalSendAndReceive(requestElement);

            return response.getValue().getMessage();
        } catch (SoapFaultClientException e) {
            throw new RuntimeException("Erreur SOAP lors de la suppression: " + e.getMessage(), e);
        } catch (WebServiceClientException e) {
            throw new RuntimeException("Erreur de communication avec le service SOAP: " + e.getMessage(), e);
        }
    }
}

