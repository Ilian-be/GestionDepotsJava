/*
Ilian BENSIAM
Paul FABRICE
Groupe : HB
Gestion d'un pressing
17/11/26
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author hbens
 */
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class Depot {
    private int num; 
    private Client client; 
    private Prestation prest;
    private double prix; 
    private LocalDateTime dateD;
    private LocalDateTime dateR;

    
    
    public Depot (int num,Client client, Prestation prest, double prix, LocalDateTime dateD){
        this.num = num;
        this.client=client;
        this.prest=prest;
        this.prix=prix;
        this.dateD=dateD;
        this.dateR=null;
        
    }
    
    @Override
    public String toString() {
        return "Depot n :"+ num +" , Client :"+ client + " , Prestation : "+prest+" , Prix : "+prix+ " , Date de depot : "+dateD+" , Date de recuperation : "+dateR;
        
    }
    
    // Enregistre le jour et l'heure de recuperation du vetement
    public void retirer(){
        dateR= LocalDateTime.now();
    }
    
    public Client getClient(){
        return client;
    }
    
    public LocalDateTime getDateR(){
        return dateR;
    }
    
    public LocalDateTime getDateD(){
        return dateD;
    }
    public void setDateR(LocalDateTime dateR){
        this.dateR =dateR;
    }
    
    
    public String versFichier(){
        //Ligne 1 : numéro, date de dépot, et deate de récuperation si elle existe
        String ligne1 = num +" : " + dateD.toString().substring(0,16);
        if (dateR != null) {
            ligne1 = ligne1 +" : "+ dateR.toString().substring(0,16);
        }
        // Le client 
        String ligne2 = client.getNom()+ " : "+client.getTel();
        // la prestation et le prix
        String prixTexte = String.format("%.2f",prix).replace(',', '.');
        String ligne3= prest.versFichier() + " : "+ prixTexte;
        
        return ligne1 + System.lineSeparator() + ligne2 + System.lineSeparator()+ ligne3;
    }
    
    
    
    
  
    
    
    
    
    
}
