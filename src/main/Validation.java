package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import main.exceptions.InvalidStructureException;

public class Validation {
    
    public static boolean checkFile(String filePath, int nbColumn, ArrayList<String> validColsNames, int nbLines) throws FileNotFoundException, InvalidStructureException{ // public pour les tests
        File file=new File(filePath);

        if (!(file.exists())){throw new FileNotFoundException();}
        
        Scanner scan=new Scanner(file);
        String[] header=scan.nextLine().split(""+ImportExport.CSVDELIMITER);
        int cptLignes=1;
        while (scan.hasNextLine()) {
            cptLignes++;
        }
        Validation.checkCols(header, nbColumn, validColsNames);
        Validation.checkLines(nbLines, cptLignes);
        scan.close();
        //Toutes les données sont des string => Pas besoin de vérifier car scan.next return un String        
        return true;    
    }

    public static void checkCols(String[] header, int nbColumn, ArrayList<String> validColsNames) throws InvalidStructureException{
        if(header.length!=nbColumn){
            if(header.length<nbColumn){
                throw new InvalidStructureException("Pas assez de colonnes dans le fichier : "+header.length+" à la place de "+nbColumn);
            }else{
                throw new InvalidStructureException("Trop de colonnes dans le fichier : "+header.length+" à la place de "+nbColumn);
            }
        }else{
            if(validColsNames!=null){
                for(String column : header){
                    if(!(validColsNames.contains(column))){
                        throw new InvalidStructureException("Colonne faussée : "+column);
                    }                
                }
            }
        }
    }

    public static void checkLines(int nbLines, int cptLignes) throws InvalidStructureException{
        if(nbLines>0){
            if(cptLignes!=nbLines){
                if(cptLignes<nbLines){
                    throw new InvalidStructureException("Pas assez de lignes : "+cptLignes+" à la place de "+nbLines);
                }else{
                    throw new InvalidStructureException("Trop de lignes : "+cptLignes+" à la place de "+nbLines);
                }
            }
        }
    }

}

