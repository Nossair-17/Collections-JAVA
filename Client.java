package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Client {
    private String codeClient;
    private String nomClient;
    private String adrClient;
    private String teleClient;
    private List<Commande> listeCommandes;

    public Client(String codeClient, String nomClient, String adrClient) {
        this.codeClient = codeClient;
        this.nomClient = nomClient;
        this.adrClient = adrClient;
        this.teleClient = "";
        this.listeCommandes = new ArrayList<>();
    }

  
    public String getCodeClient() { 
    	return codeClient; 
    	}
    
    public void setTeleClient(String tele) { 
    	this.teleClient = tele; 
    	}
    
    public String getTeleClient() { 
    	return teleClient; 
    	}
    
    public List<Commande> getListeCommandes() { 
    	return listeCommandes; 
    	}

    
    public boolean enregistrerCommande(Commande cmd) {
        if (cmd == null) return false;
        return listeCommandes.add(cmd);
    }

 
    public boolean supprimerCommande(int numCommande) {
        Iterator<Commande> it = listeCommandes.iterator();
        while (it.hasNext()) {
            if (it.next().getNumCommande() == numCommande) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Client{code=").append(codeClient)
          .append(", nom=").append(nomClient)
          .append(", adr=").append(adrClient)
          .append(", tel=").append(teleClient)
          .append(", commandes=[");
        for (Commande c : listeCommandes) {
            sb.append("\n  ").append(c.toString());
        }
        sb.append("\n]}");
        return sb.toString();
    }
}
