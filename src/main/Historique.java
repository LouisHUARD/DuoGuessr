package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.Serializable;

public class Historique implements Serializable{
    HashMap<Integer, ArrayList<Pairing>> historic;

    public Historique() {
        this.historic = new HashMap<Integer, ArrayList<Pairing>>();
    }
}
