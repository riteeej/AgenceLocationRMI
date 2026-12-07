
package serveur.implementations;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import common.Voiture;
import common.Client;
import common.EtatVoiture;
import common.Garage;
import common.Mecanicien;

import exceptions.VoitureIndisponibleException;
import exceptions.VoitureIntrouvableException;
import exceptions.GarageOccupeException;
import exceptions.GarageVideException;
import exceptions.OperationNonAutoriseeException;

import serveur.interfaces.AgenceLocation;

public class AgenceLocationImpl extends UnicastRemoteObject
        implements AgenceLocation {

    private Garage garage = new Garage();
    private List<Voiture> voitures;
    private Map<Integer, Client> locations;

    public AgenceLocationImpl() throws RemoteException {

        super();

        voitures = new ArrayList<>();
        locations = new HashMap<>();

        voitures.add(new Voiture(1, "Renault", "Clio", 80.0));
        voitures.add(new Voiture(2, "Peugeot", "208", 100.0));
        voitures.add(new Voiture(3, "Volkswagen", "Golf", 120.0));
    }

    @Override
    public synchronized List<Voiture> consulterVoitures()
            throws RemoteException {

        return new ArrayList<>(voitures);
    }

    // Location : protection contre deux locations simultanees
    @Override
    public synchronized String louerVoiture(int idVoiture, Client client)
            throws RemoteException, VoitureIntrouvableException,
            VoitureIndisponibleException {

        if (client == null) {
            return "Erreur : client invalide.";
        }

        for (Voiture voiture : voitures) {

            if (voiture.getId() == idVoiture) {

                if (voiture.getEtat() != EtatVoiture.DISPONIBLE) {
                    throw new VoitureIndisponibleException(
                            "Cette voiture n'est pas disponible.");
                }

                voiture.setEtat(EtatVoiture.LOUEE);
                locations.put(idVoiture, client);

                return "Location effectuee avec succes !";
            }
        }

        throw new VoitureIntrouvableException("Voiture introuvable.");
    }

    // Restitution
    @Override
    public synchronized String restituerVoiture(int idVoiture, Client client)
            throws RemoteException, VoitureIntrouvableException,
            OperationNonAutoriseeException {

        if (client == null) {
            return "Erreur : client invalide.";
        }

        for (Voiture voiture : voitures) {

            if (voiture.getId() == idVoiture) {

                Client proprietaire = locations.get(idVoiture);

                if (proprietaire == null) {
                    return "Cette voiture n'est pas actuellement louee.";
                }

                if (proprietaire.getId() != client.getId()) {
                    throw new OperationNonAutoriseeException(
                            "Cette voiture appartient a une autre location.");
                }

                if (voiture.getEtat() != EtatVoiture.LOUEE) {
                    return "Cette voiture ne peut pas etre restituee.";
                }

                voiture.setEtat(EtatVoiture.DISPONIBLE);
                locations.remove(idVoiture);

                return "Voiture restituee avec succes !";
            }
        }

        throw new VoitureIntrouvableException("Voiture introuvable.");
    }

    // Signalement d'une panne
    @Override
    public synchronized String signalerPanne(int idVoiture)
            throws RemoteException, VoitureIntrouvableException {

        for (Voiture voiture : voitures) {

            if (voiture.getId() == idVoiture) {

                if (voiture.getEtat() != EtatVoiture.LOUEE) {
                    return "Cette voiture n'est pas louee.";
                }

                voiture.setEtat(EtatVoiture.EN_PANNE);

                return "Panne signalee avec succes.";
            }
        }

        throw new VoitureIntrouvableException("Voiture introuvable.");
    }

    // Depot : ne pas bloquer le serveur pendant l'attente
    @Override
    public String deposerAuGarage(int idVoiture, Client client)
            throws RemoteException, VoitureIntrouvableException,
            GarageOccupeException, OperationNonAutoriseeException {

        Voiture voitureTrouvee = null;

        synchronized (this) {

            if (client == null) {
                return "Erreur : client invalide.";
            }

            for (Voiture voiture : voitures) {
                if (voiture.getId() == idVoiture) {
                    voitureTrouvee = voiture;
                    break;
                }
            }

            if (voitureTrouvee == null) {
                throw new VoitureIntrouvableException(
                        "Voiture introuvable.");
            }

            if (voitureTrouvee.getEtat() != EtatVoiture.EN_PANNE) {
                return "Cette voiture n'est pas en panne.";
            }

            Client proprietaire = locations.get(idVoiture);

            if (proprietaire == null
                    || proprietaire.getId() != client.getId()) {
                throw new OperationNonAutoriseeException(
                        "Operation non autorisee.");
            }

            // Reservation de la voiture pendant l'attente
            voitureTrouvee.setEtat(EtatVoiture.AU_GARAGE);
        }

        // L'attente se fait sans bloquer le verrou du serveur
        if (garage.entrerVoiture(voitureTrouvee)) {

            synchronized (this) {
                locations.remove(idVoiture);
            }

            return "Voiture deposee au garage avec succes.";
        }

        // Delai depasse : la voiture reste en panne et louee
        synchronized (this) {
            voitureTrouvee.setEtat(EtatVoiture.EN_PANNE);
        }

        throw new GarageOccupeException(
                "Delai d'attente depasse : garage toujours occupe.");
    }

    // Le mecanicien attend si le garage est vide
    @Override
    public String commencerReparation(Mecanicien mecanicien)
            throws RemoteException, GarageVideException {

        if (garage.commencerReparation(mecanicien)) {
            return "Reparation commencee avec succes.";
        }

        throw new GarageVideException(
                "Aucune voiture disponible pour la reparation apres attente.");
    }

    // Terminer une reparation
    @Override
    public String terminerReparation()
            throws RemoteException {

        if (garage.terminerReparation()) {
            return "Reparation terminee avec succes.";
        }

        return "Impossible de terminer la reparation.";
    }
}
