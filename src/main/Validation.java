package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import main.enums.CSVColumns;

public class Validation {
    
    private static final int nbColumn=CSVColumns.values().length;

    static boolean checkFile(String filePath) throws FileNotFoundException, InvalidStructureException{
        File file=new File(filePath);
        if (!(file.exists())){
            throw new FileNotFoundException();
        }
        Scanner scan=new Scanner(file);
        String[] header=scan.nextLine().split(""+ImportExport.CSVDELIMITER);
        scan.close();
        
        if(header.length!=Validation.nbColumn){//~MagicNumber 
            if(header.length<Validation.nbColumn){
                throw new InvalidStructureException("Pas assez de colonnes dans le fichier");
            }else{
                throw new InvalidStructureException("Trop de colonnes dans le fichier");
            }
        }else{
            for(String column: header){
                if(!(CSVColumns.getColNames().contains(column))){
                    throw new InvalidStructureException("Colonne faussée : "+column);
                }
            }
        }
        //Toutes les données sont des string => Pas besoin de vérifier car scan.next return un String        
        return true;    
    }

    public static int getNbcolumn() {
        return nbColumn;
    }
}

