package ma.emsi.voiture;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String marque;
    private String modele;
    private String matricule;

    public Voiture() {
    }

    public Voiture(String marque, String modele, String matricule) {
        this.marque = marque;
        this.modele = modele;
        this.matricule = matricule;
    }

    public Long getId() { return id; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public String getMatricule() { return matricule; }
    public void setMarque(String marque) { this.marque = marque; }
    public void setModele(String modele) { this.modele = modele; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
}