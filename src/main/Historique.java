package main;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Historique implements Serializable{
    public static int cptID = 1;
    public final int ID;
    public HashMap<Integer, ArrayList<Pairing>> historic;
    private static String path=ImportExport.getPath();


    public Historique() {
        this.historic = new HashMap<Integer, ArrayList<Pairing>>();
        this.ID = cptID++;
    }

    public void saveHistoric(){
        try(
            FileOutputStream fos = new FileOutputStream(path+"historique.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            ) 
        {
            System.out.println("Historique correctement sérialisé");
            oos.writeObject(this);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public Historique loadHistoric(){
        try (
            FileInputStream fis = new FileInputStream(path+"historique.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);
            )
        {
            System.out.println("Historique correctement désérialisé");
            return (Historique) ois.readObject();

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
