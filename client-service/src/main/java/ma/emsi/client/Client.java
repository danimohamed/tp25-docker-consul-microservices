package ma.emsi.client;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Long voitureId;

    public Client() {
    }

    public Client(String nom, String prenom, String email, Long voitureId) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.voitureId = voitureId;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public Long getVoitureId() { return voitureId; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setVoitureId(Long voitureId) { this.voitureId = voitureId; }
}