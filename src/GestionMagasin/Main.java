/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GestionMagasin;

/**
 *
 * @author atton
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Magasin magasin = new Magasin();
        int choix = 0;
        do {
            // Affichage du Menu Magasin
            System.out.println("\n===== Menu Magasin =====");
            System.out.println("1. Afficher les produits disponibles"); //
            System.out.println("2. Ajouter un produit au panier");      //
            System.out.println("3. Afficher le panier");               //
            System.out.println("4. Passer la commande");               //
            System.out.println("5. Quitter");                          //
            System.out.print("Entrez votre choix : ");
            
            // Saisie utilisateur
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                System.out.println("Veuillez entrer un nombre valide.");
                scanner.nextLine(); 
                continue;
            }
            switch (choix) {
                case 1:
                    magasin.afficherProduitsDisponibles();
                    break;
                case 2:
                    // Ajouter au panier
                    // Demander le nom du produit
                    System.out.println("Option 2 : Ajouter un produit au panier...");
                    break;
                case 3:
                    // Afficher  détails du panier
                    System.out.println("Option 3 : Afficher le panier...");
                    break;
                case 4:
                    // Logique pour passer la commande
                    System.out.println("Option 4 : Passer la commande...");
                    break;
                case 5:
                    System.out.println("Merci de votre visite. Au revoir!");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }
        } while (choix != 5);
        
        scanner.close();
    }
    
}
