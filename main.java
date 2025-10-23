package Collections;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class main {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public main(String[] args) {
        try {
           
            Commande c1 = new Commande(1, sdf.parse("12/07/2025"), "Fournisseur 1");
            Commande c2 = new Commande(2, sdf.parse("17/02/2025"), "Fournisseur 2");
            Commande c3 = new Commande(3, sdf.parse("30/12/2025"), "Fournisseur 3");
            Commande c4 = new Commande(2, sdf.parse("01/01/2025"), "Fournisseur B (doublon)"); // même num -> doublon logique

            
            Client cl1 = new Client("C001", "Dexter", "Avenue 001");
            ClientFidel cl2 = new ClientFidel("C002", "Doeaks", "Avenue 006", "001", 0.1f);

            
            cl1.enregistrerCommande(c1);
            cl1.enregistrerCommande(c3);
            cl1.enregistrerCommande(c2);

            cl2.enregistrerCommande(c2);
            cl2.enregistrerCommande(c4); 

            
            System.out.println("Avant tri (cl1):");
            System.out.println(cl1.getListeCommandes());
            Collections.sort(cl1.getListeCommandes()); 
            System.out.println("Après tri (cl1):");
            System.out.println(cl1.getListeCommandes());

            
            Set<Commande> setCommandes = new HashSet<>();
            setCommandes.add(c2);
            setCommandes.add(c4); 
            System.out.println("Set commandes (évite doublons par numCommande): " + setCommandes);

          
            Map<String, Client> mapClients = new HashMap<>();
            mapClients.put(cl1.getCodeClient(), cl1);
            mapClients.put(cl2.getCodeClient(), cl2);

            System.out.println("Map clients keys: " + mapClients.keySet());

          
            File outFile = new File("clients.txt");
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))) {
                for (Client c : mapClients.values()) {
                    bw.write("=== CLIENT ===\n");
                    bw.write(c.toString());
                    bw.write("\n");
                }
            }
            System.out.println("Fichier clients.txt écrit.");

            
            System.out.println("\n--- Contenu du fichier clients.txt ---");
            try (BufferedReader br = new BufferedReader(new FileReader(outFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }

           
            boolean sup = cl1.supprimerCommande(3);
            System.out.println("\nSuppression commande num 3 de cl1: " + sup);
            System.out.println("Liste cl1 après suppression: " + cl1.getListeCommandes());

        } catch (ParseException pe) {
            System.err.println("Erreur de parsing de date: " + pe.getMessage());
        } catch (IOException ioe) {
            System.err.println("Erreur fichier: " + ioe.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur inattendue: " + e.getMessage());
            e.printStackTrace();
        }
    }
}