package main;

public class ToolBox {

    static double[][] matriceCout=ToolBox.;
    //bloc statique ?


    //Visibilité par défault pour être utilisées dans le paquet
    public static boolean isAmong(String entry, String ... args ){
        for (String tested: args){
            if (tested.equals(entry)){
                return true; //Solution à deux returns, déplaisant !
            }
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

    static double[][]
}
