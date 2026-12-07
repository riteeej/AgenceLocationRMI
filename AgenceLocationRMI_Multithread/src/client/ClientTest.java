
package client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

import common.Voiture;
import common.Client;
import common.Mecanicien;

import serveur.interfaces.AgenceLocation;

public class ClientTest {

    public static void main(String[] args) {

        try {

            Registry registre =
                    LocateRegistry.getRegistry("localhost", 1099);

            AgenceLocation agence =
                    (AgenceLocation) registre.lookup("AgenceLocation");

            if (args.length == 0) {
                System.out.println("Veuillez preciser une operation.");
                return;
            }

            String operation = args[0];

            switch (operation) {

                case "consulter":

                    System.out.println("=== LISTE DES VOITURES ===");

                    List<Voiture> voitures =
                            agence.consulterVoitures();

                    for (Voiture voiture : voitures) {
                        System.out.println(voiture);
                    }

                    break;

                case "louer": {

                    int idVoiture = Integer.parseInt(args[1]);
                    Client client = new Client(
                            Integer.parseInt(args[2]), args[3]);

                    System.out.println(
                            agence.louerVoiture(idVoiture, client));

                    break;
                }

                case "restituer": {

                    int idVoiture = Integer.parseInt(args[1]);
                    Client client = new Client(
                            Integer.parseInt(args[2]), args[3]);

                    System.out.println(
                            agence.restituerVoiture(idVoiture, client));

                    break;
                }

                case "panne": {

                    int idVoiture = Integer.parseInt(args[1]);

                    System.out.println(
                            agence.signalerPanne(idVoiture));

                    break;
                }

                case "deposer": {

                    int idVoiture = Integer.parseInt(args[1]);
                    Client client = new Client(
                            Integer.parseInt(args[2]), args[3]);

                    System.out.println(
                            agence.deposerAuGarage(idVoiture, client));

                    break;
                }

                case "reparer": {

                    Mecanicien mecanicien = new Mecanicien(
                            Integer.parseInt(args[1]), args[2]);

                    System.out.println(
                            agence.commencerReparation(mecanicien));

                    break;
                }

                case "terminer":

                    System.out.println(
                            agence.terminerReparation());

                    break;

                default:

                    System.out.println("Operation inconnue.");

                    break;
            }

        } catch (Exception e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

