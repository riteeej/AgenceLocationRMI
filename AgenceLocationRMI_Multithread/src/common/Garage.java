
package common;

public class Garage {

    private Voiture voiture;
    private boolean occupe;

    private Voiture voitureEnReparation;
    private Mecanicien mecanicien;

    private static final long DELAI_MAX = 10000;

    public Garage() {
        this.voiture = null;
        this.occupe = false;
        this.voitureEnReparation = null;
        this.mecanicien = null;
    }

    public synchronized boolean estOccupe() {
        return occupe;
    }

    public synchronized Voiture getVoiture() {
        return voiture;
    }

    public synchronized Voiture getVoitureEnReparation() {
        return voitureEnReparation;
    }

    public synchronized Mecanicien getMecanicien() {
        return mecanicien;
    }

    // Le client attend si le garage est plein
    public synchronized boolean entrerVoiture(Voiture voiture) {

        if (voiture == null) {
            return false;
        }

        long limite = System.currentTimeMillis() + DELAI_MAX;

        while (occupe) {

            long restant = limite - System.currentTimeMillis();

            if (restant <= 0) {
                return false;
            }

            try {
                wait(restant);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        this.voiture = voiture;
        this.occupe = true;
        voiture.setEtat(EtatVoiture.AU_GARAGE);

        notifyAll();

        return true;
    }

    // Le mécanicien attend si le garage est vide
    // ou si une réparation est déjà en cours
    public synchronized boolean commencerReparation(Mecanicien mecanicien) {

        if (mecanicien == null) {
            return false;
        }

        long limite = System.currentTimeMillis() + DELAI_MAX;

        while (!occupe || voiture == null
                || voitureEnReparation != null) {

            long restant = limite - System.currentTimeMillis();

            if (restant <= 0) {
                return false;
            }

            try {
                wait(restant);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        this.voitureEnReparation = voiture;
        this.mecanicien = mecanicien;

        voitureEnReparation.setEtat(EtatVoiture.EN_REPARATION);

        this.voiture = null;
        this.occupe = false;

        notifyAll();

        return true;
    }

    public synchronized boolean terminerReparation() {

        if (voitureEnReparation == null || mecanicien == null) {
            return false;
        }

        voitureEnReparation.setEtat(EtatVoiture.DISPONIBLE);

        voitureEnReparation = null;
        mecanicien = null;

        notifyAll();

        return true;
    }
}
