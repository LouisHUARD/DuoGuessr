package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.Serializable;

public class Historique implements Serializable{
    public static int cptID = 1;
    public final int ID;
    public HashMap<Integer, ArrayList<Pairing>> historic;

    public Historique() {
        this.historic = new HashMap<Integer, ArrayList<Pairing>>();
        this.ID = cptID++;
    }
}
