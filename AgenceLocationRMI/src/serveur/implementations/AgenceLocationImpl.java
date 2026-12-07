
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

    // Louer une voiture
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

    // Restituer une voiture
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

                voiture.setEtat(EtatVoiture.DISPONIBLE);
                locations.remove(idVoiture);

                return "Voiture restituee avec succes !";
            }
        }

        throw new VoitureIntrouvableException("Voiture introuvable.");
    }

    // Signaler une panne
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

    // Deposer une voiture au garage
    @Override
    public synchronized String deposerAuGarage(int idVoiture, Client client)
            throws RemoteException, VoitureIntrouvableException,
            GarageOccupeException, OperationNonAutoriseeException {

        if (client == null) {
            return "Erreur : client invalide.";
        }

        for (Voiture voiture : voitures) {

            if (voiture.getId() == idVoiture) {

                if (voiture.getEtat() != EtatVoiture.EN_PANNE) {
                    return "Cette voiture n'est pas en panne.";
                }

                Client proprietaire = locations.get(idVoiture);

                if (proprietaire == null
                        || proprietaire.getId() != client.getId()) {
                    throw new OperationNonAutoriseeException(
                            "Operation non autorisee.");
                }

                if (garage.entrerVoiture(voiture)) {

                    locations.remove(idVoiture);

                    return "Voiture deposee au garage avec succes.";
                }

                throw new GarageOccupeException(
                        "Garage occupe. Impossible de deposer la voiture.");
            }
        }

        throw new VoitureIntrouvableException("Voiture introuvable.");
    }

    // Commencer une reparation
    @Override
    public synchronized String commencerReparation(Mecanicien mecanicien)
            throws RemoteException, GarageVideException {

        if (!garage.estOccupe()) {
            throw new GarageVideException("Le garage est vide.");
        }

        if (garage.commencerReparation(mecanicien)) {
            return "Reparation commencee avec succes.";
        }

        return "Impossible de commencer la reparation.";
    }

    // Terminer une reparation
    @Override
    public synchronized String terminerReparation()
            throws RemoteException {

        if (garage.terminerReparation()) {
            return "Reparation terminee avec succes.";
        }

        return "Impossible de terminer la reparation.";
    }
}
