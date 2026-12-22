/*
Ilian BENSIAM
Paul FABRICE 
Groupe :HB
Gestion d'un pressing 
17/11/26
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;



/**
 *
 * @author hbens
 */
public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs; 
    private Scanner sc = new Scanner(System.in);
    
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 100;
    
    private static final String FICH_CLIENTS="FichierClients.txt";
    private static final String FICH_DEPOTS="FichierDepots.txt";
    
    
    public Etablissement(String nom, double [][] tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
        
        nbreClients=0;  
        nbreDepots=0;
        
        tabClients = new Client[MAX_CLIENTS];
        tabDepots= new Depot [MAX_DEPOTS];
    }
    
    public void afficher(){
        System.out.println("Le nom de l'etablissement est : "+nom);
        System.out.println("Nombre de clients : "+nbreClients);
        System.out.println("Le nombre de Depots : "+nbreDepots);
        for(int i=0;i<nbreClients;i++){
            System.out.println(tabClients[i]);
        }   
        for(int i=0;i<nbreDepots;i++){
            System.out.println(tabDepots[i]);
        }
    }
    
    private double enregistrer(Client client,Prestation prest){
        int num=nbreDepots +1;
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime date=LocalDateTime.now();
        tabDepots[nbreDepots]= new Depot(num,client,prest,prix, date);
        nbreDepots++;
        return prix;
    }
    
      public Client ajouter(String nom,String tel){
        Client c = rechercher(nom,tel);
        
        if(c == null){
            c=inserer(new Client(nom,tel)); 
        }
        return c;
      }
      
     public Client ajouter (String nom, String tel, String email){
         Client c =rechercher(nom,tel);
         if(c==null){
             c =inserer(new Client(nom,tel,email));
         }
         return c ; 
     }
     
     
     
     //Prestation express
     public double ajouter(Client client,char categorie, boolean repassage){
         Prestation prest = new PrestationExpress(categorie,repassage );
         return enregistrer(client,prest);
     }
     
     //Prestation Standard
     public double ajouter(Client client,char categorie){
         Prestation prest = new PrestationStandard(categorie);
         return enregistrer(client,prest);
     }
     
     
     //Prestation intensive
     public double ajouter(Client client,char categorie, int typeTache){
         Prestation prest= new PrestationIntensive(categorie,typeTache);
         return enregistrer(client,prest);
     }
     public Client rechercher (String nom,String tel){
         for (int i=0;i<nbreClients;i++){
             if(tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)){
                 return tabClients[i];
             }
         }
         
         return null;
     }
         
    private Client inserer(Client c ){
        if(nbreClients==MAX_CLIENTS){
            return null;
        }
    int i = 0;
    while(i<nbreClients && c.placerApres(tabClients[i])){
        i++;
    }
    for(int j=nbreClients;j>i;j--){
        tabClients[j] = tabClients[j-1];
    }
    tabClients[i]=c;
    nbreClients++;
    return c; 
    
    }
    public void deposer(){
        System.out.print("Nom du client : ");
        String nom= sc.next();
        System.out.print("Telephone : ");
        String tel=sc.next();
        
        
        //Si le client n'existe pas
        Client c = rechercher(nom,tel);
        if (c==null){
            c= ajouter(nom,tel);
        }
        
        int choix=1;
        while(choix!=0){
            System.out.println("Prestation 1 = express, 2 = standard, 3 = intensive, 0 = terminer");
            choix=lireEntier();
            if ( choix < 0 || choix > 3){
                System.out.println("Choix invalide.");
                continue;
            }
            
            if(choix!=0){
                System.out.print("Categorie (A,B ou C) : ");
                char categorie = sc.next().toUpperCase().charAt(0);
                while(categorie !='A' && categorie !='B' && categorie !='C'){
                    categorie= sc.next().toUpperCase().charAt(0);
                }
                double prix=0;
                
                if (choix==1){
                    System.out.print("Repassage ? (1 = oui, 0 = non) : ");
                    int rep = lireEntier();
                    prix= ajouter(c, categorie, rep ==1);
                } else if (choix==2) {
                    prix = ajouter(c,categorie);
                }else {
                    System.out.print("Type de tache(1 = sueur, 2 = vin, 3 = graisse, 4 = encre) : ");
                    int typeTache = lireEntier();
                    while (typeTache <1 || typeTache > 4){
                        System.out.print("Type invalide (1 a 4) :");
                        typeTache = lireEntier();
                    }
                    prix= ajouter(c,categorie, typeTache);
                }
                System.out.println("Prix : "+String.format("%.2f",prix)+ "euros");
            }
        }
    }
    
    
    
    public void retirer(){
        System.out.print("Nom du client : ");
        String nom = sc.next();
        System.out.print("Telephone : ");
        String tel=sc.next();
        
        Client c =rechercher(nom,tel);
        if(c==null){
            System.out.println("Client inconnu.");
        }else {
            int nbRetires = 0;
            for(int i =0; i < nbreDepots; i++){
                if (tabDepots[i].getClient() == c && tabDepots[i].getDateR() == null) {
                    tabDepots[i].retirer();
                    System.out.println(tabDepots[i]);
                    nbRetires++;    
            }
            }
            if (nbRetires == 0){
                System.out.println("Aucun depot a recuperer.");
            }
           
        }
    }
    
    // Affiche tous les depots effectue a une date donnee
    public void lister(LocalDate dateD){
        for(int i = 0;i< nbreDepots;i++){
            LocalDate d =tabDepots[i].getDateD().toLocalDate();
            if ( d.equals(dateD)){
                System.out.println(tabDepots[i]);
            }
        }
    }
    
    //Affiche tous les depots d'un client entre deux dates 
    public void lister(String nom,String tel,LocalDate dateDeb,LocalDate dateFin){
            for(int i=0; i < nbreDepots; i++){
                Depot dep=tabDepots[i];
                LocalDate d = dep.getDateD().toLocalDate();
                
                boolean bonClient = dep.getClient().getNom().equals(nom) && dep.getClient().getTel().equals(tel);
                boolean apresDebut = d.isAfter(dateDeb) || d.equals(dateDeb);
                boolean avantFin = d.isBefore(dateFin) || d.equals(dateFin);
                
                if(bonClient && apresDebut && avantFin){
                    System.out.println(dep);
            }
        }
    }
    
    
    
    
    
      public void versFichierClients() throws IOException{
        FileWriter fw=new FileWriter(FICH_CLIENTS);
        for(int i=0;i<nbreClients;i++){
            String a=tabClients[i].versFichier();
            fw.write(a+ System.lineSeparator());
        }      
        fw.close();
    }
      
      
      public void depuisFichierClients() throws FileNotFoundException, IOException{
          FileReader fr =  new FileReader (FICH_CLIENTS);
          BufferedReader br= new BufferedReader(fr);
          String ligne = br.readLine();
          nbreClients =0;
          
          
          while (ligne!= null) {
              String [] b =ligne.split(" : ");
              Client client= null;
              if( b.length == 2){
                  client= new Client(b[0],b[1]);
              }else {
                  client= new Client(b[0],b[1],b[2]);
              }
              ligne= br.readLine();
              tabClients[nbreClients]= client;
              nbreClients++;
          } 
          fr.close();
                  
          
      }
      
      public void versFichierDepots() throws IOException {
          FileWriter fw= new FileWriter(FICH_DEPOTS);
          for(int i =0;i<nbreDepots;i++){
              fw.write(tabDepots[i].versFichier()+ System.lineSeparator());
          }
          fw.close();
      }
      
      
      public void depuisFichierDepots() throws IOException{
          FileReader fr= new FileReader(FICH_DEPOTS);
          BufferedReader br = new BufferedReader(fr);
          nbreDepots = 0;
          
          String ligne1 = br.readLine();
          while ( ligne1 != null){
              String ligne2 = br.readLine();
              String ligne3= br.readLine();
              
              //numéro, date de dépot et de recupération
              String[] partie1 =ligne1.split(" : ");
              int num = Integer.parseInt(partie1[0]);
              LocalDateTime dateD = LocalDateTime.parse(partie1[1]);
              
              //on retrouve le client
              String[] partie2 = ligne2.split(" : ");
              Client client=rechercher(partie2[0],partie2[1]);
              
              //catégorie,prix
              String[] partie3=ligne3.split(" : ");
              char categorie= partie3[0].charAt(0);
              double prix= Double.parseDouble(partie3[partie3.length -1]);
              
              Prestation prest;
              if(partie3.length == 2){
                  prest= new PrestationStandard(categorie);
              }else if (partie3[1].equals("true")){
                  prest= new PrestationExpress(categorie,true);
              }else if (partie3[1].equals("false")){
                  prest = new PrestationExpress(categorie,false);
              }else {
                  prest= new PrestationIntensive(categorie,Integer.parseInt(partie3[1]));
              }
              
              Depot depot = new Depot( num,client, prest, prix , dateD);
              if(partie1.length ==3){
                  depot.setDateR(LocalDateTime.parse(partie1[2]));
              }
              tabDepots[nbreDepots]= depot;
              nbreDepots++;
              ligne1=br.readLine();             
          }
          br.close();
      }
      
      public int lireEntier(){
          while(!sc.hasNextInt()){
              System.out.print("Entrez un nombre : ");
              sc.next();
          }
          return sc.nextInt();
      }
      public LocalDate lireDate(){
          while(true){
              try {
                  return LocalDate.parse(sc.next());
              } catch (DateTimeParseException ex) {
                  System.out.print("Date invalide (aaaa-mm-jj) : ");
              }
          }
      }
        
      
        
        
    }
            
    
    
    

