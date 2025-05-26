package main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

import javax.print.DocFlavor.STRING;

import main.enums.CSVColumns;

public class ImportExport {
    // — [poo]import par fichier de format csv, répondant à la structure donnée
    // — [poo]export d’un résultat sous format csv
    private static final String PATH=System.getProperty("user.dir")+File.separator+"res"+File.separator;
    private final String SAVEPATH=ImportExport.PATH+"saves"+File.separator;
    private final String IMPORTPATH=ImportExport.PATH+"imports"+File.separator;

    private final ArrayList<String> columnsPreset=CSVColumns.getColNames();

    public static final char CSVDELIMITER=';';

    public ArrayList<Adolescent> importAdolescents(String fileName){
        
        String filePath=this.IMPORTPATH+fileName;
        System.out.println(filePath);

        ArrayList<Adolescent> adolescents=new ArrayList<>();


        String[] ligne;

        String foreName,name,country,birthDate;

        HashMap<Criterion, String> criteria=new HashMap<>();

        try {
            Validation.checkFile(filePath);

            Scanner scan=new Scanner(new File(filePath));            

            String[] header=this.getHeader(scan);
            for(String col: header){
                System.out.print(col+" ");
            }
            System.out.println("");
            int[] headerIdx=this.headerIdx(header);
    
            while (scan.hasNextLine()) {
                ligne=scan.nextLine().split(""+ImportExport.CSVDELIMITER);


                foreName=ligne[headerIdx[0]];
                name=ligne[headerIdx[1]];
                country=ligne[headerIdx[2]];
                birthDate=ligne[headerIdx[3]];
                for(Criterion c : Criterion.values()){
                    criteria.put(c, ligne[headerIdx[c.ordinal()+3]]);
                }
                if(this.logicalCriteria(criteria)){//isCoherent => Laisser logicalCriteria sinon on a un problème
                    adolescents.add(new Adolescent(name, foreName, criteria.get(Criterion.GENDER), birthDate, country, criteria));
                }//Sont passés les adolescents inCohérents !

            }
            scan.close();

        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        } catch (InvalidStructureException ex){
            System.out.println(ex.getMessage());
        }

        return adolescents;
    }

    public void exportPairing(Pairing pairing){
        String name=pairing.getGuestCountry()+"-"+pairing.getHostCountry()+"-"+pairing.getPairingDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
        String ligne="";
        
        File saveFile=new File(this.SAVEPATH+name);
        try{

            BufferedWriter bw=new BufferedWriter(new FileWriter(saveFile));  
            bw.write("Guest"+ImportExport.CSVDELIMITER+"Score de compatibilité"+ImportExport.CSVDELIMITER+"Host");
            
            //TODO Gérer le cas où le fichier existe => write()!=append() ?
            for(Pair p: pairing.getPairs()){
                ligne=""+p.getGuest()+ImportExport.CSVDELIMITER+p.getScore()+ImportExport.CSVDELIMITER+p.getHost();
                bw.write(ligne);
                bw.newLine();
            }

        }catch(IOException ex){
            System.out.println(ex.getMessage());
        }
    }

    private String[] getHeader(Scanner scan){
        String[] header=null;
        if(scan.hasNextLine()){
            header=(scan.nextLine().split(""+ImportExport.CSVDELIMITER));
        }
        return header;
    }

    private int[] headerIdx(String[] header){//Objectif : avoir l'indice des c
        int[] columnIdx=new int[header.length];
        int cpt=0;
        for(String colName : columnsPreset){
            if(columnsPreset.indexOf(colName)!=-1){//TODO Ajouter à Validation en tant que InvalidStructure de colName not Among 
                columnIdx[cpt]=columnsPreset.indexOf(colName);
            }
            cpt++;
        }
        for(int i : columnIdx){
            System.out.print(i+" ");
        }
        System.out.print('\n');

        return columnIdx;
    }


    // // private int getIdx(String value, String[] list){
    // //     int idx=-1;
    // //     boolean trouve=false;
    // //     int cpt=0;
    // //     while((cpt<value.length())&&(!trouve)){
    // //         if(list[cpt].equals(value)){
    // //             idx=cpt;
    // //             trouve=true;
    // //         }
    // //         cpt++;
    // //     }

    // //     return idx;
    // // }

    /**
    // Vérifie la cohérence d'un adolescent, e.g si toutes les valeurs entrées soit cohérent selon le type (boolean) ou cohérent selon le genre de valeurs attendues , quand c'est possible.
     * 
     * @return True si l'adolescent est cohérent, False sinon
     */


    public boolean logicalCriteria(HashMap<Criterion, String> criteria){//Vérifie la cohérence de la valeur : 1) "yes" ou "no" pour les booléens 2) un des valeurs connues pour les critères à réponses limitées
        //private 
        boolean logical=true;
        String value;
        for (Criterion c: criteria.keySet()){
            value=criteria.get(c);
            try{
                this.logicalCriterion(c, value);
            }
            catch(ExceptionCritere e){
                System.out.println(e.getMessage());
                criteria.put(c, "");//Choix : Nullifier le critère, le rend équivalent à non rempli !
            }
            catch(ExceptionCritereBoolean e){
                System.out.println(e.getMessage());
                return false;
            }
            catch(ExceptionCritereGender e){
                System.out.println(e.getMessage());
                criteria.put(c,"other");
            }
        }
        return logical; //True si c'est bon ou corrigé / False si c'est impossible à corriger ET DONC l'adolescent est viré à l'import
        //TODO : A deplacer lors de l'écriture de l'import
        //TODO : Exception critiques
    }

 public boolean logicalCriterion(Criterion c, String value) throws ExceptionCritere,ExceptionCritereBoolean,ExceptionCritereGender{
        boolean logical=true;
        if (c.getTYPE()=='B'){
            if(!(ToolBox.isAmong(value,"yes","no"))){
                throw new ExceptionCritereBoolean("Booléen incorrect \""+value+"\": Adolescent à retirer");
            }
        
        } else if (c==Criterion.GENDER){
            if(!(ToolBox.isAmong(value, "male","female","other"))){
                throw new ExceptionCritereGender("Critère GENDER incorrect \""+value+"\"");
            }
        
        }else if (c==Criterion.PAIR_GENDER){ //Null empêche de fusionner avec la partie supérieure
            if(!(ToolBox.isAmong(value, "male","female","other",""))){
                throw new ExceptionCritere("Critère PAIR GENDER incorrect \""+value+"\"")
                ;}
        
        }else if (c==Criterion.HISTORY){
            if(!(ToolBox.isAmong(value, "other","same",""))){
                throw new ExceptionCritere("Critère HISTORY incorrect\""+value+"\"");
            }
        
        }else if((c==Criterion.GUEST_FOOD)||(c==Criterion.HOST_FOOD)){
            if(!(ToolBox.isAmong(value, "nonuts","vegetarian","nonuts,vegetarians","vegetarian,nonuts",""))){ //TODO split
                throw new ExceptionCritere("Critère GUEST_FOOD ou HOST_FOOD incorrect\""+value+"\"");
            }
        }
        return logical;
    }

    public static void main(String[] args){

        ImportExport impexp=new ImportExport();
        ArrayList<Adolescent> guestsTest = impexp.importAdolescents("guests.csv"); //TODO Enlever le gender d'Adolescent pour ne garder que le critère ?

        // ArrayList<Adolescent> hostsTest = impexp.importAdolescents("hosts.csv");
        for(Adolescent a: guestsTest){
            System.out.println(a);
            System.out.println("PATH");
        }

    }

}
