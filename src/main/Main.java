package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {
    
    public Main(){
    }

    /**
     * Va crÃ©er une matrice de paires, dont les lignes sont les guests et les hosts les colonnes. On exÃ©cutera ensuite l'algorithme Hongrois dessus pour trouver
     * les appariements Ã  couts minimaux.
     * 
     * @param guests Une liste d'adolescents qui cherchent Ã  Ãªtre accueilis.
     * 
     * @param hosts Une liste d'adolescents qui se proposent comme hÃ´tes.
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

    private double[][] getTheScoreMatrix(Pair[][] pairingMatrix){ // Permet d'avoir une matrice ne contenant que les scores, ce qui pourrait s'avÃ©rer utile Ã  l'exÃ©cution de l'algorithme Hongrois.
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
            if(guest.getHistory().equals("other")){
                //VÃ©rifier que lastPaired est dans host est potentiellement inutile
                if((hosts.contains(guest.getLastPaired()))&&(guest.getLastPaired().getHistory().equals("other"))){ //Si l'host existe et qu'il veut aussi le other
                    initialPairs.add(new Pair(guest, guest.getLastPaired()));//On garde les pointeurs
                    hosts.remove(guest.getLastPaired());
                    guestsToBeRemoved.add(guest);
                }
            }
        }
        guests.removeAll(guestsToBeRemoved);//PlutÃ´t moche, mais seul moyen de ne pas violer l'intÃ©gritÃ© du forEach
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
        criteriaA.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaA.put(Criterion.GUEST_FOOD, "vegetarian");
        criteriaA.put(Criterion.HOST_FOOD, "");
        criteriaA.put(Criterion.HOBBIES, "cinema,hiking,reading");
        criteriaA.put(Criterion.GENDER, "male");
        criteriaA.put(Criterion.PAIR_GENDER, "female");
        criteriaA.put(Criterion.HISTORY, "other");
        Adolescent A=new Adolescent("null", "null", "male", "2005-02-01", "ES", criteriaA);
        hosts.add(A);

        HashMap<Criterion, String> criteriaB=new HashMap<>();
        criteriaB.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaB.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaB.put(Criterion.GUEST_FOOD, "nonuts");
        criteriaB.put(Criterion.HOST_FOOD, "nonuts");
        criteriaB.put(Criterion.HOBBIES, "sports,technology");
        criteriaB.put(Criterion.GENDER, "female");
        criteriaB.put(Criterion.PAIR_GENDER, "male");
        criteriaB.put(Criterion.HISTORY, "other");
        Adolescent B=new Adolescent("null", "null", "female", "2004-06-15", "ES", criteriaB);
        hosts.add(B);

        HashMap<Criterion, String> criteriaC=new HashMap<>();
        criteriaC.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaC.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaC.put(Criterion.GUEST_FOOD, "vegetarian,nonuts");
        criteriaC.put(Criterion.HOST_FOOD, "vegetarian");
        criteriaC.put(Criterion.HOBBIES, "cinema,reading");
        criteriaC.put(Criterion.GENDER, "other");
        criteriaC.put(Criterion.PAIR_GENDER, "other");
        criteriaC.put(Criterion.HISTORY, "other");
        Adolescent C=new Adolescent("null", "null", "other", "2005-03-20", "ES", criteriaC);
        hosts.add(C);

        HashMap<Criterion, String> criteriaD=new HashMap<>();
        criteriaD.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaD.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaD.put(Criterion.GUEST_FOOD, "");
        criteriaD.put(Criterion.HOST_FOOD, "");
        criteriaD.put(Criterion.HOBBIES, "sports,hiking");
        criteriaD.put(Criterion.GENDER, "male");
        criteriaD.put(Criterion.PAIR_GENDER, "female");
        criteriaD.put(Criterion.HISTORY, "other");
        Adolescent D=new Adolescent("null", "null", "male", "2004-10-10", "ES", criteriaD);
        hosts.add(D);

        HashMap<Criterion, String> criteriaW=new HashMap<>();
        criteriaW.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaW.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaW.put(Criterion.GUEST_FOOD, "");
        criteriaW.put(Criterion.HOST_FOOD, "vegetarian");
        criteriaW.put(Criterion.HOBBIES, "cinema,hiking,reading");
        criteriaW.put(Criterion.GENDER, "female");
        criteriaW.put(Criterion.PAIR_GENDER, "");
        criteriaW.put(Criterion.HISTORY, "other");
        Adolescent W=new Adolescent("null", "null", "female", "2005-01-01", "ES", criteriaW);
        guests.add(W);

        HashMap<Criterion, String> criteriaX=new HashMap<>();
        criteriaX.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaX.put(Criterion.HOST_HAS_ANIMAL, "yes");
        criteriaX.put(Criterion.GUEST_FOOD, "");
        criteriaX.put(Criterion.HOST_FOOD, "nonuts");
        criteriaX.put(Criterion.HOBBIES, "sports,technology");
        criteriaX.put(Criterion.GENDER, "male");
        criteriaX.put(Criterion.PAIR_GENDER, "female");
        criteriaX.put(Criterion.HISTORY, "");
        Adolescent X=new Adolescent("null", "null", "male", "2004-06-16", "ES", criteriaX);
        guests.add(X);

        HashMap<Criterion, String> criteriaY=new HashMap<>();
        criteriaY.put(Criterion.GUEST_ANIMAL_ALLERGY, "yes");
        criteriaY.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaY.put(Criterion.GUEST_FOOD, "nonuts");
        criteriaY.put(Criterion.HOST_FOOD, "vegetarian");
        criteriaY.put(Criterion.HOBBIES, "reading,technology");
        criteriaY.put(Criterion.GENDER, "other");
        criteriaY.put(Criterion.PAIR_GENDER, "other");
        criteriaY.put(Criterion.HISTORY, "other");
        Adolescent Y=new Adolescent("null", "null", "other", "2004-10-11", "ES", criteriaY);
        guests.add(Y);

        
        HashMap<Criterion, String> criteriaZ=new HashMap<>();
        criteriaZ.put(Criterion.GUEST_ANIMAL_ALLERGY, "no");
        criteriaZ.put(Criterion.HOST_HAS_ANIMAL, "no");
        criteriaZ.put(Criterion.GUEST_FOOD, "vegetarian,nonuts");
        criteriaZ.put(Criterion.HOST_FOOD, "");
        criteriaZ.put(Criterion.HOBBIES, "sports");
        criteriaZ.put(Criterion.GENDER, "female");
        criteriaZ.put(Criterion.PAIR_GENDER, "male");
        criteriaZ.put(Criterion.HISTORY, "other");
        Adolescent Z=new Adolescent("null", "null", "female", "2004-07-01", "ES", criteriaZ);
        guests.add(Z);

        Main main=new Main();

        // System.out.println("Score total : "+X.compatibilityScore(B));
        
        Pair[][] appari=main.makeAPairingMatrix(guests,hosts);
        double[][] matrix=main.getTheScoreMatrix(appari);

        main.affichageMatrice(matrix);
    

    }

}

