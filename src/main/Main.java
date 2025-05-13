package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {
    
    public Main(){
    }

    /**
     * Va créer une matrice de paires, dont les lignes sont les guests et les hosts les colonnes. On exécutera ensuite l'algorithme Hongrois dessus pour trouver
     * les appariements à couts minimaux.
     * 
     * @param guests Une liste d'adolescents qui cherchent à être accueilis.
     * 
     * @param hosts Une liste d'adolescents qui se proposent comme hôtes.
     */
    public Pair[][] makeAPairingMatrix(ArrayList<Adolescent> guestsList, ArrayList<Adolescent> hostsList){
        
        Adolescent[] vide=new Adolescent[0];
        Adolescent[] guests=guestsList.toArray(vide);
        Adolescent[] hosts=hostsList.toArray(vide);
        
        Pair[][] pairingMatrix=new Pair[guests.length][hosts.length];

        int ligne,colonne;

        ligne=0;
        for(Adolescent guest: guests){
            colonne=0;
            for(Adolescent host: hosts){
                pairingMatrix[ligne][colonne]=new Pair(guest, host);
                colonne++;
            }
            ligne++;
        }


        return pairingMatrix;
    }

    private double[][] getTheScoreMatrix(Pair[][] pairingMatrix){ // Permet d'avoir une matrice ne contenant que les scores, ce qui pourrait s'avérer utile à l'exécution de l'algorithme Hongrois.
        double[][] scoreMatrix=new double[pairingMatrix.length][pairingMatrix[0].length];
        
        for(int lig=0; lig<scoreMatrix.length; lig++){
            for(int col=0; col<scoreMatrix[0].length; col++){
                scoreMatrix[lig][col]=pairingMatrix[lig][col].getScore();
            }
        }

        return scoreMatrix;
    }

    private ArrayList<Pair> removeBFFs(List<Adolescent> guests, List<Adolescent> hosts){
        ArrayList<Pair> initialPairs=new ArrayList<>();
        //TODO : Trouver une alternative
        ArrayList<Adolescent> guestsToBeRemoved=new ArrayList<>();

        for(Adolescent guest: guests){
            if(guest.getHistory().equals("same")){
                //Vérifier que lastPaired est dans host est potentiellement inutile
                if((hosts.contains(guest.getLastPaired()))&&(guest.getLastPaired().getHistory().equals("same"))){ //Si l'host existe et qu'il veut aussi le same
                    initialPairs.add(new Pair(guest, guest.getLastPaired()));//On garde les pointeurs
                    hosts.remove(guest.getLastPaired());
                    guestsToBeRemoved.add(guest);
                }
            }
        }
        guests.removeAll(guestsToBeRemoved);//Plutôt moche, mais seul moyen de ne pas violer l'intégrité du forEach
        return initialPairs;
    }

    public ArrayList<Pair> createPairingList(ArrayList<Adolescent> guests, ArrayList<Adolescent> hosts){
        ArrayList<Pair> pairingList=removeBFFs(guests, hosts);


        
        Pair[][] pairingMatrix=makeAPairingMatrix(guests, hosts);
        double[][] scoreMatrix=getTheScoreMatrix(pairingMatrix);
        // ArrayList<Pair> optimalPairs=hungorithm(scoreMatrix);

        // pairingList.addAll(optimalPairs);

        return pairingList;
    }
  
    public void affichageMatrice(double[][] matrix){
        String affichage="";
        for(int lig=0; lig<matrix.length; lig++){
            for(int col=0; col<matrix[0].length; col++){
                affichage+=matrix[lig][col]+" ";
            }
            affichage+="\n";
        }
        System.out.println(affichage);
    }

    public static void main(String[] args){

        ArrayList<Adolescent> guests=new ArrayList<>();
        ArrayList<Adolescent> hosts=new ArrayList<>();

        HashMap<Criterion, String> criteriaA=new HashMap<>();
        criteriaA.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaA.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaA.put(Criterion.GUEST_FOOD, "");
        criteriaA.put(Criterion.HOST_FOOD, "vegetarian");
        criteriaA.put(Criterion.HOBBIES, "pol,sci");
        criteriaA.put(Criterion.GENDER, "other");
        criteriaA.put(Criterion.PAIR_GENDER, "female");
        criteriaA.put(Criterion.HISTORY, "");
        Adolescent A=new Adolescent("null", "null", "other", "2004-02-01", "ES", criteriaA);
        hosts.add(A);

        HashMap<Criterion, String> criteriaB=new HashMap<>();
        criteriaB.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaB.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaB.put(Criterion.GUEST_FOOD, "");
        criteriaB.put(Criterion.HOST_FOOD, "nonuts");
        criteriaB.put(Criterion.HOBBIES, "lit,fen");
        criteriaB.put(Criterion.GENDER, "male");
        criteriaB.put(Criterion.PAIR_GENDER, "male");
        criteriaB.put(Criterion.HISTORY, "");
        Adolescent B=new Adolescent("null", "null", "male", "2007-02-01", "ES", criteriaB);
        hosts.add(B);

        HashMap<Criterion, String> criteriaC=new HashMap<>();
        criteriaC.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaC.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaC.put(Criterion.GUEST_FOOD, "");
        criteriaC.put(Criterion.HOST_FOOD, "");
        criteriaC.put(Criterion.HOBBIES, "pol,rac");
        criteriaC.put(Criterion.GENDER, "female");
        criteriaC.put(Criterion.PAIR_GENDER, "other");
        criteriaC.put(Criterion.HISTORY, "");
        Adolescent C=new Adolescent("null", "null", "female", "2006-11-01", "ES", criteriaC);
        hosts.add(C);

        HashMap<Criterion, String> criteriaD=new HashMap<>();
        criteriaD.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaD.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaD.put(Criterion.GUEST_FOOD, "");
        criteriaD.put(Criterion.HOST_FOOD, "");
        criteriaD.put(Criterion.HOBBIES, "mus,sci");
        criteriaD.put(Criterion.GENDER, "female");
        criteriaD.put(Criterion.PAIR_GENDER, "other");
        criteriaD.put(Criterion.HISTORY, "");
        Adolescent D=new Adolescent("null", "null", "female", "2005-12-01", "ES", criteriaD);
        hosts.add(D);

        HashMap<Criterion, String> criteriaW=new HashMap<>();
        criteriaW.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaW.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaW.put(Criterion.GUEST_FOOD, "");
        criteriaW.put(Criterion.HOST_FOOD, "");
        criteriaW.put(Criterion.HOBBIES, "sci,lit");
        criteriaW.put(Criterion.GENDER, "female");
        criteriaW.put(Criterion.PAIR_GENDER, "other");
        criteriaW.put(Criterion.HISTORY, "");
        Adolescent W=new Adolescent("null", "null", "female", "2006-10-01", "ES", criteriaW);
        guests.add(W);

        HashMap<Criterion, String> criteriaX=new HashMap<>();
        criteriaX.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaX.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaX.put(Criterion.GUEST_FOOD, "vegetarian");
        criteriaX.put(Criterion.HOST_FOOD, "");
        criteriaX.put(Criterion.HOBBIES, "mus, rae");
        criteriaX.put(Criterion.GENDER, "female");
        criteriaX.put(Criterion.PAIR_GENDER, "other");
        criteriaX.put(Criterion.HISTORY, "");
        Adolescent X=new Adolescent("null", "null", "female", "2007-04-01", "ES", criteriaX);
        guests.add(X);

        HashMap<Criterion, String> criteriaY=new HashMap<>();
        criteriaY.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaY.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaY.put(Criterion.GUEST_FOOD, "");
        criteriaY.put(Criterion.HOST_FOOD, "");
        criteriaY.put(Criterion.HOBBIES, "sci,pol");
        criteriaY.put(Criterion.GENDER, "other");
        criteriaY.put(Criterion.PAIR_GENDER, "male");
        criteriaY.put(Criterion.HISTORY, "");
        Adolescent Y=new Adolescent("null", "null", "other", "2006-01-01", "ES", criteriaY);
        guests.add(Y);

        
        HashMap<Criterion, String> criteriaZ=new HashMap<>();
        criteriaZ.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaZ.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaZ.put(Criterion.GUEST_FOOD, "");
        criteriaZ.put(Criterion.HOST_FOOD, "");
        criteriaZ.put(Criterion.HOBBIES, "rae");
        criteriaZ.put(Criterion.GENDER, "male");
        criteriaZ.put(Criterion.PAIR_GENDER, "");
        criteriaZ.put(Criterion.HISTORY, "");
        Adolescent Z=new Adolescent("null", "null", "male", "2004-07-01", "ES", criteriaZ);
        guests.add(Z);

        Main main=new Main();

        Pair[][] appari=main.makeAPairingMatrix(guests,hosts);
        double[][] matrix=main.getTheScoreMatrix(appari);

        main.affichageMatrice(matrix);
    }

}

