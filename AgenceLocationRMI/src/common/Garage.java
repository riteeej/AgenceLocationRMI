
package common;

public class Garage {

    private Voiture voiture;
    private boolean occupe;

    private Voiture voitureEnReparation;
    private Mecanicien mecanicien;

    public Garage() {
        this.voiture = null;
        this.occupe = false;
        this.voitureEnReparation = null;
        this.mecanicien = null;
    }

    public boolean estOccupe() {
        return occupe;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public Voiture getVoitureEnReparation() {
        return voitureEnReparation;
    }

    public Mecanicien getMecanicien() {
        return mecanicien;
    }

    public boolean entrerVoiture(Voiture voiture) {

        if (occupe || voiture == null) {
            return false;
        }

        this.voiture = voiture;
        this.occupe = true;
        voiture.setEtat(EtatVoiture.AU_GARAGE);

        return true;
    }

    public boolean commencerReparation(Mecanicien mecanicien) {

        if (!occupe || voiture == null || mecanicien == null) {
            return false;
        }

        if (voitureEnReparation != null) {
            return false;
        }

        this.voitureEnReparation = voiture;
        this.mecanicien = mecanicien;

        voitureEnReparation.setEtat(EtatVoiture.EN_REPARATION);

        // Le mecanicien recupere la voiture :
        // le garage devient libre.
        this.voiture = null;
        this.occupe = false;

        return true;
    }

    public boolean terminerReparation() {

        if (voitureEnReparation == null || mecanicien == null) {
            return false;
        }

        voitureEnReparation.setEtat(EtatVoiture.DISPONIBLE);

        voitureEnReparation = null;
        mecanicien = null;

        return true;
    }
}
