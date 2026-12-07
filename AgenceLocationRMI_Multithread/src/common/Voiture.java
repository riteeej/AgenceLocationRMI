package common;
import java.io.Serializable;
public class Voiture implements Serializable {
    private int id;
    private String marque;
    private String modele;
    private double prixParJour;
    private EtatVoiture etat;
    public Voiture(int id, String marque, String modele, double prixParJour) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.prixParJour = prixParJour;
        this.etat = EtatVoiture.DISPONIBLE;
        
    }
    public int getId() {
    return id;
    }

    public String getMarque() {
    return marque;
    }

    public String getModele() {
    return modele;
    }

    public double getPrixParJour() {
    return prixParJour;
    }

    public EtatVoiture getEtat() {
    return etat;
    }
    public void setEtat(EtatVoiture etat) {
    this.etat = etat;
    }
    @Override
    public String toString() {
        return "Voiture [id=" + id
            + ", marque=" + marque
            + ", modele=" + modele
            + ", prixParJour=" + prixParJour
            + ", etat=" + etat + "]";
}

}