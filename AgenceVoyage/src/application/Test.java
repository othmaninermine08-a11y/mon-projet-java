package application;

import java.util.Scanner;
import java.util.ArrayList;

import model.Personne;
import model.Client;
import model.Destination;
import model.Voyage;
import model.Reservation;
import model.AgenceVoyage;
import model.Affichable;

public class Test {

    public static void main(String[] args) {
    	System.out.println("TEST START");
        Scanner sc = new Scanner(System.in);

        AgenceVoyage av = new AgenceVoyage("5 Etoiles");

        ArrayList<Client> clients = new ArrayList<>();
        ArrayList<Voyage> voyages = new ArrayList<>();

        ClientDAO cdao = new ClientDAO();
        DestinationDAO ddao = new DestinationDAO();
        VoyageDAO vdao = new VoyageDAO();
        ReservationDAO rdao = new ReservationDAO();

        System.out.println(
            "===== BIENVENUE A L'AGENCE "
            + av.getNomAgence() + " ====="
        );


        // ==================================
        // 1. AJOUT DES CLIENTS
        // ==================================

        System.out.print("Nombre de clients : ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nClient " + (i + 1));

            System.out.print("Nom : ");
            String nom = sc.nextLine();

            System.out.print("Prenom : ");
            String prenom = sc.nextLine();

            System.out.print("Email : ");
            String mail = sc.nextLine();

            Client c = new Client(nom, prenom, mail, 0);

            cdao.ajouterClient(c);

            if (c.getNum() > 0) {

                clients.add(c);

                System.out.println("Client enregistre !");

            } else {

                System.out.println("Echec de l'enregistrement !");
            }
        }


        // ==================================
        // 2. AJOUT DES VOYAGES
        // ==================================

        System.out.print("\nNombre de voyages : ");
        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {

            System.out.println("\nVoyage " + (i + 1));

            System.out.print("Ville : ");
            String ville = sc.nextLine();

            System.out.print("Pays : ");
            String pays = sc.nextLine();

            System.out.print("Description : ");
            String description = sc.nextLine();

            System.out.print("Prix : ");
            double prix = sc.nextDouble();

            System.out.print("Nombre de places : ");
            int places = sc.nextInt();
            sc.nextLine();

            Destination d = new Destination(
                ville, pays, description
            );

            ddao.ajouterDestination(d);

            if (d.getIdDestination() > 0) {

                Voyage v = new Voyage(
                    0, d, prix, places
                );

                vdao.ajouterVoyage(v);

                if (v.getNumeroVoyage() > 0) {

                    voyages.add(v);
                    av.ajouterVoyage(v);

                    System.out.println("Voyage enregistre !");

                } else {

                    System.out.println("Echec de l'ajout du voyage !");
                }

            } else {

                System.out.println("Echec de l'ajout de la destination !");
            }
        }


        // ==================================
        // 3. AFFICHAGE DES CLIENTS
        // ==================================

        System.out.println("\n===== LISTE DES CLIENTS =====");

        for (Personne p : clients) {

            if (p instanceof Client) {

                Client c = (Client) p;

                System.out.println("Numero : " + c.getNum());
                System.out.println("Nom : " + c.getNom());
                System.out.println("Prenom : " + c.getPrenom());
                System.out.println("Email : " + c.getMail());

                System.out.println("--------------------");
            }
        }


        // ==================================
        // 4. CREATION DES RESERVATIONS
        // ==================================

        if (clients.isEmpty() || voyages.isEmpty()) {

            System.out.println(
                "\nImpossible de creer une reservation."
            );

        } else {

            System.out.print("\nNombre de reservations : ");
            int k = sc.nextInt();

            for (int i = 0; i < k; i++) {

                System.out.println("\nReservation " + (i + 1));


                // Choisir un client
                System.out.println("\n===== CLIENTS =====");

                for (Client c : clients) {

                    System.out.println(
                        c.getNum() + " - "
                        + c.getNom() + " "
                        + c.getPrenom()
                    );
                }

                Client clientChoisi = null;

                do {

                    System.out.print("Numero du client : ");
                    int choixClient = sc.nextInt();

                    for (Client c : clients) {

                        if (c.getNum() == choixClient) {
                            clientChoisi = c;
                            break;
                        }
                    }

                    if (clientChoisi == null) {
                        System.out.println("Numero invalide !");
                    }

                } while (clientChoisi == null);


                // Choisir un voyage
                System.out.println("\n===== VOYAGES =====");

                for (Voyage v : voyages) {

                    v.afficherVoyage();
                    System.out.println("--------------------");
                }

                Voyage voyageChoisi = null;

                do {

                    System.out.print("Numero du voyage : ");
                    int choixVoyage = sc.nextInt();

                    for (Voyage v : voyages) {

                        if (v.getNumeroVoyage() == choixVoyage) {
                            voyageChoisi = v;
                            break;
                        }
                    }

                    if (voyageChoisi == null) {
                        System.out.println("Numero invalide !");
                    }

                } while (voyageChoisi == null);


                // Verifier les places disponibles
                int nombrePersonnes;

                do {

                    System.out.println(
                        "Places disponibles : "
                        + voyageChoisi.getNombrePlace()
                    );

                    System.out.print("Nombre de personnes : ");
                    nombrePersonnes = sc.nextInt();

                    if (nombrePersonnes <= 0
                            || nombrePersonnes > voyageChoisi.getNombrePlace()) {

                        System.out.println("Nombre de personnes invalide !");
                    }

                } while (nombrePersonnes <= 0
                        || nombrePersonnes > voyageChoisi.getNombrePlace());


                // Creer la reservation
                Reservation r = new Reservation(
                    0,
                    clientChoisi,
                    voyageChoisi,
                    nombrePersonnes
                );

                rdao.ajouterReservation(r);


                // Verifier l'enregistrement
                if (r.getNumeroReservation() > 0) {

                    av.ajouterReservation(r);

                    // Diminuer les places disponibles
                    voyageChoisi.setNombrePlace(
                        voyageChoisi.getNombrePlace() - nombrePersonnes
                    );

                    vdao.modifierNombrePlace(voyageChoisi);

                    System.out.println(
                        "Reservation ajoutee avec succes !"
                    );

                    System.out.println(
                        "Prix total : "
                        + r.calculerPrixTotal() + " DT"
                    );

                } else {

                    System.out.println("Echec de la reservation !");
                }
            }
        }


        // ==================================
        // 5. AFFICHAGE DES ELEMENTS
        // ==================================

        ArrayList<Affichable> elements = new ArrayList<>();

        elements.addAll(voyages);
        elements.addAll(av.getReservations());

        System.out.println("\n===== AFFICHAGE DES ELEMENTS =====");

        for (Affichable a : elements) {

            a.afficher();

            System.out.println("--------------------");
        }


        // ==================================
        // 6. AFFICHAGE DES VOYAGES DE MYSQL
        // ==================================

        System.out.println("\n===== VOYAGES DE LA BASE DE DONNEES =====");

        ArrayList<Voyage> listeVoyages = vdao.getAllVoyages();

        if (listeVoyages.isEmpty()) {

            System.out.println("Aucun voyage trouve.");

        } else {

            for (Voyage v : listeVoyages) {

                v.afficherVoyage();

                System.out.println("--------------------");
            }
        }


        sc.close();

        System.out.println("\n===== FIN DU PROGRAMME =====");
    }
}