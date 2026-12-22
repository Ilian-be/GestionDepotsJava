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

public class PrestationExpress extends Prestation {

    private boolean repassage;

    public PrestationExpress(char categorie,boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }
       
    

    @Override
    public double nettoyage(double[][] tabTarifs){
        double prix = super.nettoyage(tabTarifs);
        if(repassage){
            prix=prix+tabTarifs[3][colonne()];
        }
        return prix;
    }
    @Override 
    public String toString() {
        return "Prestation Express : "+super.toString() +" , Repassage : " + repassage;
    }
    @Override
    public String versFichier(){
        return super.versFichier() + " : " + repassage;
    }
    
    
}
