package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import main.enums.CSVColumns;
import main.exceptions.InvalidStructureException;

public class Validation {
    
    private static final int nbColumn=CSVColumns.getColumnsPreset().size();

    public static boolean checkFile(String filePath) throws FileNotFoundException, InvalidStructureException{ // public pour les tests
        File file=new File(filePath);
        if (!(file.exists())){
            throw new FileNotFoundException();
        }
        Scanner scan=new Scanner(file);
        String[] header=scan.nextLine().split(""+ImportExport.CSVDELIMITER);
        scan.close();
        // System.out.println("Nombre de colonnes trouvées : "+header.length);
        // System.out.println("Nombres de colonnes à avoir : "+Validation.nbColumn);
        if(header.length!=Validation.nbColumn){ 
            if(header.length<Validation.nbColumn){
                throw new InvalidStructureException("Pas assez de colonnes dans le fichier");
            }else{
                throw new InvalidStructureException("Trop de colonnes dans le fichier");
            }
        }else{
            for(String column: header){
                if(!(CSVColumns.getColumnsPreset().contains(column))){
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

