package main;

public enum Criterion {
    //Instances
    GUEST_ANIMAL_ALLERGY('B'),HOST_HAS_ANIMAL('B'),GUEST_FOOD('T'), 
    HOST_FOOD('T'), HOBBIES('T'), GENDER('T'), PAIR_GENDER('T'), 
    HISTORY('T');
    
    //Attribut(s)
    private char TYPE;

    //Constructeur
    Criterion(char TYPE){
        this.TYPE=TYPE;
    }

    //Acesseur
    public char getTYPE() {
        return TYPE;
    }


}
