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
public class PrestationStandard extends Prestation {
    
    public PrestationStandard(char categorie) {
        super( categorie);
    }
    
     @Override
     public double detachage(double[][] tabTarifs){
         return tabTarifs[2][colonne()];
     }
     @Override 
     public double nettoyage(double[][] tabTarifs){
         return super.nettoyage(tabTarifs)+ tabTarifs[3][colonne()];
     }
    @Override
    public String toString() {
        return "Prestation Standard : " + super.toString();
    }

}
