
package serveur.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

import common.Voiture;
import common.Client;
import common.Mecanicien;

import exceptions.VoitureIndisponibleException;
import exceptions.VoitureIntrouvableException;
import exceptions.GarageOccupeException;
import exceptions.GarageVideException;
import exceptions.OperationNonAutoriseeException;

public interface AgenceLocation extends Remote {

    List<Voiture> consulterVoitures() throws RemoteException;

    String louerVoiture(int idVoiture, Client client)
            throws RemoteException,
            VoitureIntrouvableException,
            VoitureIndisponibleException;

    String restituerVoiture(int idVoiture, Client client)
            throws RemoteException,
            VoitureIntrouvableException,
            OperationNonAutoriseeException;

    String signalerPanne(int idVoiture)
            throws RemoteException,
            VoitureIntrouvableException;

    String deposerAuGarage(int idVoiture, Client client)
            throws RemoteException,
            VoitureIntrouvableException,
            GarageOccupeException,
            OperationNonAutoriseeException;

    String commencerReparation(Mecanicien mecanicien)
            throws RemoteException,
            GarageVideException;

    String terminerReparation()
        throws RemoteException;
}
