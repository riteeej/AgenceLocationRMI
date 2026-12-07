
package client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

import common.Voiture;
import common.Client;
import common.Mecanicien;

import exceptions.VoitureIndisponibleException;
import exceptions.VoitureIntrouvableException;

import serveur.interfaces.AgenceLocation;

public class ClientLocation {

    public static void main(String[] args) {

        try {

            Registry registre =
                    LocateRegistry.getRegistry("localhost", 1099);

            AgenceLocation agence =
                    (AgenceLocation) registre.lookup("AgenceLocation");

            Client c1 = new Client(1, "Ahmed");
            Mecanicien m1 = new Mecanicien(1, "Ali");

            System.out.println("=== VOITURES AVANT LOCATION ===");

            List<Voiture> voitures = agence.consulterVoitures();

            for (Voiture voiture : voitures) {
                System.out.println(voiture);
            }

            System.out.println("\n=== LOCATION ===");

            String resultat = agence.louerVoiture(1, c1);
            System.out.println(resultat);

            System.out.println("\n=== DEUXIEME TENTATIVE ===");

            try {
                agence.louerVoiture(1, c1);

            } catch (VoitureIndisponibleException e) {
                System.out.println("Exception detectee : " + e.getMessage());

            } catch (VoitureIntrouvableException e) {
                System.out.println("Exception detectee : " + e.getMessage());
            }

            System.out.println("\n=== SIGNALER UNE PANNE ===");

            String resultat3 = agence.signalerPanne(1);
            System.out.println(resultat3);

            System.out.println("\n=== DEPOT AU GARAGE ===");

            String resultat4 = agence.deposerAuGarage(1, c1);
            System.out.println(resultat4);

            System.out.println("\n=== DEBUT DE LA REPARATION ===");

            String resultat5 = agence.commencerReparation(m1);
            System.out.println(resultat5);

            System.out.println("\n=== FIN DE LA REPARATION ===");

            String resultat6 = agence.terminerReparation();
            System.out.println(resultat6);

            System.out.println("\n=== VOITURES APRES REPARATION ===");

            voitures = agence.consulterVoitures();

            for (Voiture voiture : voitures) {
                System.out.println(voiture);
            }

        } catch (Exception e) {

            System.out.println("Erreur de communication avec le serveur :");
            e.printStackTrace();

        }
    }
}
