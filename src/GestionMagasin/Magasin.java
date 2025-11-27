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
public class Magasin {
    private List<Produit> stock ;

    public Magasin() {
    this.stock = new ArrayList<>() ;
}// Création le tableau liste

    public void ajouterProduit(Produit produit) {
    this.stock.add(produit) ; 
    System.out.println(produit.getNom() + " a été ajouté au magasin.");
}
    
    public void afficherProduitsDisponibles() {
        if (stock.isEmpty()) {
            System.out.println("Aucun produit n'est actuellement disponible dans le magasin.");
            return;
        }
        System.out.println("Produits Disponibles") ;
        for (Produit p : stock) {
            p.AfficherInfos(); 
        }
}
  
    public Produit trouverProduitParNom(String nom) {
        for (Produit p : stock) {
            if (p.getNom().equalsIgnoreCase(nom)) { // Utilisation d'equalsIgnoreCase pour une meilleure recherche
                return p;
            }
        } 
        return null; 
    }
}
    
