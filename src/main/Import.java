package main;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Import {
    // — [poo]import par fichier de format csv, répondant à la structure donnée
    // — [poo]export d’un résultat sous format csv
    private static final String PATH=System.getProperty("user.dir")+File.separator+"res"+File.separator;
    private final String SAVEPATH=Import.PATH+"sauvegardes"+File.separator;
    private final String IMPORTPATH=Import.PATH+"imports"+File.separator;

    public static final char CSVDELIMITER=';';

    private static final String[] CSVCOLUMNS=new String[]
    {"FORENAME","NAME","COUNTRY","BIRTH_DATE","GUEST_ANIMAL_ALLERGY","HOST_HAS_ANIMAL","GUEST_FOOD_CONSTRAINT","HOBBIES","GENDER","GENDER","PAIR_GENDER","HISTORY"};

    public ArrayList<Adolescent> importAdolescents(String filePath){
        
        ArrayList<Adolescent> adolescents=new ArrayList<>();
                    File file=new File(filePath);

        Scanner scan=new Scanner(filePath);            

        try {
            Validation.checkFile(filePath);

            String[] header=this.getHeader(scan);
            while (scan.hasNextLine()) {
                
            }

        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        } catch (InvalidStructureException ex){
            System.out.println(ex.getMessage());
        }

        return adolescents;
    }

    private String[] getHeader(Scanner scan){
        String[] header;
        if(scan.hasNextLine()){
            header=(scan.nextLine().split(""+Import.CSVDELIMITER))
        }
        return header;
    }

    private int[] headerIdx(String[] header){//Objectif : avoir l'indice des c
        int[] columnIdx=new int[header.length];
        int cpt=0;
        for(String colName : Import.CSVCOLUMNS){
            if(this.getIdx(colName, header)!=-1){//TODO Ajouter à Validation en tant que InvalidStructure de colName not Among 
                co[cpt]=
            }
            cpt++;
        }

        return columnIdx;
    }

    private int getIdx(String value, String[] list){
        int idx=-1;
        boolean trouve=false;
        while()

        return idx;
    }

}
