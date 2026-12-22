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
public class Client {

    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    @Override
    public String toString() {
        String s = "Nom : "+nom+" , Telephone : "+tel;
        if(email!=null){
            s=s+" , Email : "+email;
        }
        return s;
    }

    public boolean placerApres(Client autre) {
        int comp=this.nom.compareTo(autre.nom);
        if(comp==0){
            comp=this.tel.compareTo(autre.tel);
        }
        return comp>0;
     }
    
    
  public String getNom(){
      return nom;
  }
  
  public String getTel(){
      return tel;
  }
  public String versFichier(){
      String info = nom +" : "+tel;
      if (!(email==null || email.equals(""))){
          info += " : " + email;
      }
      return info; 
  }
  
}
