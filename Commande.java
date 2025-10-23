package Collections;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

public class Commande implements Comparable<Commande> {
    private int numCommande;
    private Date dateCommande;
    private String nomFournisseur;

    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Commande(int numCommande, Date dateCommande, String nomFournisseur) {
        this.numCommande = numCommande;
        this.dateCommande = dateCommande;
        this.nomFournisseur = nomFournisseur;
    }

   
    public int getNumCommande() { 
    	return numCommande; 
    	}
    
    public void setNumCommande(int numCommande) { 
    	this.numCommande = numCommande; 
    	}

    public Date getDateCommande() { 
    	return dateCommande; 
    	}
    
    public void setDateCommande(Date dateCommande) { 
    	this.dateCommande = dateCommande; 
    	}

    public String getNomFournisseur() { 
    	return nomFournisseur; 
    	}
    
    public void setNomFournisseur(String nomFournisseur) { 
    	this.nomFournisseur = nomFournisseur; 
    	}

    @Override
    public String toString() {
        return "Commande{" +
                "num=" + numCommande +
                ", date=" + (dateCommande != null ? sdf.format(dateCommande) : "null") +
                ", fournisseur='" + nomFournisseur + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Commande)) return false;
        Commande other = (Commande) obj;
        return this.numCommande == other.numCommande;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numCommande);
    }

    
    @Override
    public int compareTo(Commande other) {
        if (this.dateCommande == null && other.dateCommande == null) return 0;
        if (this.dateCommande == null) return -1;
        if (other.dateCommande == null) return 1;
        return this.dateCommande.compareTo(other.dateCommande);
    }
}
