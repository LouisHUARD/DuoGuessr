package main;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ToolBox {

    //Permet de mofiier facilement le poids associé au respect ou non des critères.
    public static double[][] poidsCritères=new double[][]{{5.0},{0.0,-2.0,-1.0},{18.0,0.0,-1.0},{-0.5}};
    //Explication:
    //Ligne 0 => Cout initial
    //Ligne 1 => Gestion du genre : si aucun satisfait, si hôte satisfait, si guest satisfait
    //Ligne 2 => Gestion de l'âge : deltaAgeAVerifier,si non satisfait, si satisfait
    //Ligne 3 => Réduction du cout/hobby en commun

    //Visibilité par défault pour être utilisées dans le paquet
    public static boolean isAmong(String entry, String ... args ){
        for (String tested: args){
            if (tested.equalsIgnoreCase(entry)){
                return true; //Solution à deux returns, déplaisant !
            }//TO DO : Séparer en deux fonctions car parfois inutile de vérifier la case (Ex:Tous ceux cochés de bouton)
        }
        return false;
    }

    public static Boolean stringToBoolean(String value){ //Convertit string en Boolean pour éviter d'avoir false si le string est incorrecte 
        Boolean resultat=null;
        if(ToolBox.isAmong(value, "yes","no")){
             if(value.equals("yes")){
                resultat=Boolean.valueOf("true");
             }else{
                resultat=Boolean.valueOf("false");
             }
        }
        return resultat;
    }

    public static Boolean dateRange(LocalDate d1, LocalDate d2, long limit){
        long dateDiff=Math.abs(ChronoUnit.MONTHS.between(d1,d2));
        return dateDiff<=limit;
    }

}
