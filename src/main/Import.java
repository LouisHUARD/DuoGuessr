package main;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.util.ArrayList;

public class Import {
    // — [poo]import par fichier de format csv, répondant à la structure donnée
    // — [poo]export d’un résultat sous format csv
    private final String PATH=System.getProperty("user.dir")+File.separator+"res"+File.separator;
    private final String SAVEPATH=PATH+"sauvegardes"+File.separator;
    private final String IMPORTPATH=PATH+"imports"+File.separator;

    private final char CSVDELIMITER=';';

    public ArrayList<Adolescent> importAdolescents(String filePath){
        try {
            BufferedReader bf=new BufferedReader(new FileReader(filePath));            
        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        }

        ArrayList<Adolescent> adolescents=new ArrayList<>();
        
    }

    private String[] getHeader(String filePath){

    }

    public ArrayList<Adolescent>[] sortGuestsFromHosts(){

    }

}
