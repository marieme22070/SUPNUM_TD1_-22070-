package SOA.TD1.service;

import SOA.TD1.model.Serveur;
import SOA.TD1.repository.ServeurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServeurService {
    
    @Autowired
    private ServeurRepository serveurRepository;
    
    // Créer un serveur
    public Serveur creerServeur(String nom) {
        if (serveurRepository.existsByNom(nom)) {
            throw new RuntimeException("Un serveur avec le nom '" + nom + "' existe déjà");
        }
        Serveur serveur = new Serveur(nom);
        return serveurRepository.save(serveur);
    }
    
    // Lister tous les serveurs
    public List<Serveur> listerTousLesServeurs() {
        return serveurRepository.findAll();
    }
    
    // Renommer un serveur
    public Serveur renommerServeur(Long id, String nouveauNom) {
        Optional<Serveur> serveurOpt = serveurRepository.findById(id);
        if (serveurOpt.isEmpty()) {
            throw new RuntimeException("Serveur avec l'ID " + id + " non trouvé");
        }
        
        // Vérifier si le nouveau nom existe déjà
        if (serveurRepository.existsByNom(nouveauNom)) {
            throw new RuntimeException("Un serveur avec le nom '" + nouveauNom + "' existe déjà");
        }
        
        Serveur serveur = serveurOpt.get();
        serveur.setNom(nouveauNom);
        return serveurRepository.save(serveur);
    }
    
    // Récupérer le statut d'un serveur
    public Boolean getStatutServeur(Long id) {
        Optional<Serveur> serveurOpt = serveurRepository.findById(id);
        if (serveurOpt.isEmpty()) {
            throw new RuntimeException("Serveur avec l'ID " + id + " non trouvé");
        }
        return serveurOpt.get().getStatut();
    }
    
    // Démarrer un serveur (mettre son statut à true)
    public Serveur demarrerServeur(Long id) {
        Optional<Serveur> serveurOpt = serveurRepository.findById(id);
        if (serveurOpt.isEmpty()) {
            throw new RuntimeException("Serveur avec l'ID " + id + " non trouvé");
        }
        Serveur serveur = serveurOpt.get();
        serveur.setStatut(true);
        return serveurRepository.save(serveur);
    }
    
    // Arrêter un serveur (mettre son statut à false)
    public Serveur arreterServeur(Long id) {
        Optional<Serveur> serveurOpt = serveurRepository.findById(id);
        if (serveurOpt.isEmpty()) {
            throw new RuntimeException("Serveur avec l'ID " + id + " non trouvé");
        }
        Serveur serveur = serveurOpt.get();
        serveur.setStatut(false);
        return serveurRepository.save(serveur);
    }
    
    // Supprimer un serveur (un serveur en cours d'exécution ne peut pas être supprimé)
    public void supprimerServeur(Long id) {
        Optional<Serveur> serveurOpt = serveurRepository.findById(id);
        if (serveurOpt.isEmpty()) {
            throw new RuntimeException("Serveur avec l'ID " + id + " non trouvé");
        }
        Serveur serveur = serveurOpt.get();
        if (serveur.getStatut()) {
            throw new RuntimeException("Impossible de supprimer le serveur. Le serveur est en cours d'exécution (statut = true)");
        }
        serveurRepository.delete(serveur);
    }
    
    // Méthode utilitaire pour obtenir un serveur par ID
    public Serveur getServeurById(Long id) {
        return serveurRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Serveur avec l'ID " + id + " non trouvé"));
    }
}
