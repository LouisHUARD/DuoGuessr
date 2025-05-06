package main;

public class Pair {
    private int score;
    private Adolescent guest;
    private Adolescent host;
 
    public Pair(int score, Adolescent guest, Adolescent host){
        this.score=score;
        this.guest=guest;
        this.guest.setLastPaired(host);
        this.host=host;
        this.host.setLastPaired(guest);
    }
    

}