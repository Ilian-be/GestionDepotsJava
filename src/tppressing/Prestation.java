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
// Classe abstraite : on ne crée jamais une "prestation" seule 
public  abstract class Prestation {
    
    private char categorie;
    
    // Ne peux pas être abstrait car les sous classes l'appellent 
    public Prestation(char categorie){
        this.categorie=categorie; 
    }
    
    
    //   Colonne du tableau des tarifs , pas abstraite car valable pour toutes
    protected int colonne(){
        if(categorie =='A'){
            return 0;
        } else if (categorie == 'B'){
            return 1;
        }else {
            return 2;
        }
    }
    
    // Non abstraite car toute les prestations ont un lavage au meme tarif ( sauf intensive)
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][colonne()];
    }
    // Non abstraite car toute les prestations ont un lavage au meme tarif
    public double sechage(double[][] tabTarifs){
        return tabTarifs[1][colonne()];
    }
    // Non abstraite car 0 par défaut
    public double detachage(double[][] tabTarifs){
        return 0;
    }
    // Non abstraite la some est comune a toutes les prestations ( express et standard la complète)
    public double nettoyage(double[][] tabTarifs){
        return lavage(tabTarifs)+sechage(tabTarifs)+detachage(tabTarifs);
    }
    // Non abstraite car valables pour toutes
     @Override
    public String toString() {
        return "Categorie : "+ categorie;
    }  
    //Non abstraite car valables pour toutes
    public String versFichier(){
        return ""+categorie;
    }
}
   
