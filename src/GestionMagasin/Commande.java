/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionMagasin;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author atton
 */
public class Commande {
    private int idCommande ;
    private Client client ;
    private List<Produit> produitsCommande ;
    private double total ;
// Initialiser la commande    
    
public Commande(int idCommande, Client client, Panier panier) {
    this.idCommande = idCommande ;
    this.client = client ;
    this.produitsCommande = new ArrayList<>(panier.getproduit()) ;
    this.total = total ;
}

public void afficherDetailsCommande() {
    System.out.println("Commande numéro :\n" + idCommande + "\n client" + client + "\nProduits commandés :\n" + produitsCommande + "\nTotal commande :\n" + total);
}

}
