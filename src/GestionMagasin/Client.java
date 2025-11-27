/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionMagasin;

/**
 *
 * @author atton
 */
public class Client {
    private String id ;
    private String nom ; 
    private String email ;
// Initialiser le client 
    
public Client(String id, String nom, String email) 
{
    this.id = id ;
    this.nom = nom ;
    this.email = email ;
} // Les infos du client 
    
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

public String getemail() {
    return email ;
}// rechercher les infos du client

public void setemail(String email) {
    this.email = email;
}// ajouter/changer les infos du client 

public void AfficherInfos() {
    System.out.println("ID" + id + "\nNom :" + nom + "\nAdresse Mail :" + email);
}
}
