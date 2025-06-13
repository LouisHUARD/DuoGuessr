package main;

import java.io.Serializable;

public class Pair implements Comparable<Pair>, Serializable{
    private double score;
    protected Adolescent guest;
    protected Adolescent host;
 
    public Pair(double score, Adolescent guest, Adolescent host){
        this.score=score;
        this.guest=guest;
        this.guest.setLastPaired(host);
        this.host=host;
        this.host.setLastPaired(guest);
    }
    
    public Pair(Adolescent guest, Adolescent host){
        this(guest.compatibilityScore(host), guest, host);
    }

    public Adolescent getHost() {
        return host;
    }
    public Adolescent getGuest() {
        return guest;
    }
    public double getScore() {
        return score;
    }

    // public static double[][] createCostMatrix(){

    // }
    public int compareTo(Pair othePair){
        return this.guest.compareTo(othePair.guest);
    }

    public String toString(){//sans le score, pour IHM
        return this.guest.toStringName()+"<--->"+this.host.toStringName();
    }
    public String toStringScore(){
        return this.guest.toStringName()+"<--"+this.score+"-->"+this.host.toStringName();
    }

}