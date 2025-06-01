package main;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Pairing implements Serializable{
    private LocalDate pairingDate;
    private String guestCountry;
    private String hostCountry; //Utiliser l'énumération ici ?
    private ArrayList<Pair> pairs;
    
    public Pairing(LocalDate pariringDate, String guestCountry, String hostCountry, ArrayList<Pair> pairs){
        this.pairingDate=pariringDate;
        this.guestCountry=guestCountry;
        this.hostCountry=hostCountry;
        this.pairs=pairs;
    }
    
public String getGuestCountry() {
    return guestCountry;
}
public String getHostCountry() {
    return hostCountry;
}
public LocalDate getPairingDate() {
    return pairingDate;
}
public ArrayList<Pair> getPairs() {
    return pairs;
}

}
