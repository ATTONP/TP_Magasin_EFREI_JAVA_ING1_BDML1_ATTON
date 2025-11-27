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
public class Panier {
    private List<Produit> produits ;
// Constructeur de la liste ( Arraylist() )

public Panier(){
    this.produits = new ArrayList<>() ;
}// Création le tableau liste
    
public void ajouterProduit(Produit produit) {
    produits.add(produit) ; // à modifier
}

public void supprimerProduit(Produit produit) {
    produits.remove(produit) ; 
}

public void afficherPanier() {
    System.out.println(produits) ;
}

public double calculerTotal() {
   double total = 0 ;
   for( Produit p : produits) {
        total =  p.getprix()*p.getquantité() ; 
      }
   return total;
} // Public double quand ça doit retourner un double 

public List<Produit> getproduit() {
    return  produits ;
}
}
