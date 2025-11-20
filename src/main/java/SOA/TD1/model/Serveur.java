package SOA.TD1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "serveurs")
public class Serveur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du serveur est obligatoire")
    @Column(nullable = false, unique = true)
    private String nom;

    @Column(nullable = false)
    private Boolean statut = false;  // false = arrêté, true = démarré

    public Serveur() {
    }

    public Serveur(String nom) {
        this.nom = nom;
        this.statut = false;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }
}
