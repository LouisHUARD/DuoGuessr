package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Validation {
    
    private static final int nbColumn=12;

    static boolean checkFile(String filePath) throws FileNotFoundException, InvalidStructureException{
        File file=new File(filePath);
        if (!(file.exists())){
            throw new FileNotFoundException();
        }
        Scanner scan=new Scanner(file);
        String[] header=scan.nextLine().split(""+ImportExport.CSVDELIMITER);
        scan.close();
        if(header.length!=Validation.nbColumn){//~MagicNumber 
            if(header.length<1){
                throw new InvalidStructureException("Pas assez de colonnes dans le fichier");
            }else{
                throw new InvalidStructureException("Trop de colonnes dans le fichier");
            }
        }
        //Toutes les données sont des string => Pas besoin de vérifier car scan.next return un String        
        return true;    
    }


}

