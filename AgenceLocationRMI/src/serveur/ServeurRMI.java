package serveur;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import serveur.implementations.AgenceLocationImpl;

public class ServeurRMI {

    public static void main(String[] args) {

        try {

            Registry registre = LocateRegistry.createRegistry(1099);

            AgenceLocationImpl agence = new AgenceLocationImpl();

            registre.rebind("AgenceLocation", agence);

            System.out.println("Serveur RMI demarre avec succes !");
            System.out.println("Service AgenceLocation disponible.");

        } catch (Exception e) {

            System.out.println("Erreur lors du demarrage du serveur :");
            e.printStackTrace();

        }
    }
}