/*
Ilian BENSIAM
Paul FABRICE
Groupe : HB
Gestion d'un pressing
17/11/26
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author hbens
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        double [][ ]tabTarifs={{8,12,14},{4,4.20,4.40},{3,4.5,5.25},{5,5,8}};
        
        //1. Création de l'établissement 
        Etablissement e =new Etablissement("Pressing", tabTarifs);
        
        // 2. Chargement des fichiers
        e.depuisFichierClients();
        e.depuisFichierDepots();
        
        
        //3. Menu 
        Scanner sc = new Scanner(System.in);
        int choix = -1;
        while(choix!=0){
            System.out.println();
            System.out.println("====MENU====");
            System.out.println("1 : Deposer des vetements");
            System.out.println("2 : Recuperer des vetements");
            System.out.println("3 : Lister les depots d'un jour");
            System.out.println("4 : Lister les depots d'un client entre deux dates");
            System.out.println("5 : Afficher l'etablissement");
            System.out.println("0 ; Quitter");
            System.out.println("Votre choix : ");
            choix=sc.nextInt();
            
            if(choix==1){
                e.deposer();
            } else if (choix ==2){
                e.retirer();
            } else if ( choix == 3){
                System.out.print("Date (aaaa-mm-jj) : ");
                LocalDate date = LocalDate.parse(sc.next());
                e.lister(date);
            } else if (choix ==4){
                System.out.print("Nom du client : ");
                String nom=sc.next();
                System.out.print("Telephone : ");
                String tel=sc.next();
                System.out.print("Date de debut(aaaa-mm-jj) : ");
                LocalDate debut= LocalDate.parse(sc.next());
                System.out.print("Date de fin (aaaa-mm-jj) : ");
                LocalDate fin=LocalDate.parse(sc.next());
                e.lister(nom,tel,debut,fin);
            }else if(choix ==5){
                e.afficher();
            }
        }
        e.versFichierClients();
        e.versFichierDepots();
        System.out.println("Donnees sauvegardees. Au revoir !");
        
        
        
    }
        
    }
        