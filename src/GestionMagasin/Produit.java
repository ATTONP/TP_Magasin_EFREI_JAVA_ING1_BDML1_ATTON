/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionMagasin;

/**
 *
 * @author atton
 */
public class Produit {
    private String id ;
    private String nom ; 
    private int prix ;
    private int quantité ;
// Initialiser le produit 
    
public Produit(String id, String nom, int prix, int quantité) 
{
    this.id = id ;
    this.nom = nom ;
    this.prix = prix ;
    this.quantité = quantité ;
} // Les infos du produit 
    
public String getid() {
    return id ;
}

public void setid(String id) {
    this.id = id;
}

public String getnom() {
    return nom ;
}

public void setnom(String nom) {
    this.nom = nom;
}

public int getprix() {
    return prix ;
}

public void setprix(int prix) {
    this.prix = prix;
}

public int getquantité() {
    return quantité ;
} // Les get pour obtenir les infos

public void setquantité(int quantité) {
    this.quantité = quantité;
} // les set pour pouvoir changer les valeurs

public void AfficherInfos() {
    System.out.println("ID" + id + "\nNom :" + nom + "\nPrix :" + prix + "\nStock :" + quantité);
}

    String getNom() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
