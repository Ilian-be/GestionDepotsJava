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
public class PrestationIntensive extends PrestationStandard { 
    
    private int typeTache;
    private static final double [] MAJORATIONS = {0.1 , 0.2 , 0.3 , 0.4 };
    
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    @Override 
    public double lavage(double[][] tabTarifs){
        return super.lavage(tabTarifs)*(1+MAJORATIONS[typeTache-1]);
    }
    @Override
    public double detachage(double[][] tabTarifs){
        return super.detachage(tabTarifs)*(1+MAJORATIONS[typeTache -1]);
    }
    @Override
    public String toString() {
        return "Prestation Intensive : " + super.toString() + " , Type de tache "+typeTache;
    }
    
    @Override 
    public String versFichier(){
        return super.versFichier() + " : " + typeTache;
    }
    
    
    
    
}
