package main;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Adolescent {
    private String lastname;
    private String forename;
    private String gender;
    private final LocalDate BIRTHDATE;
    private final String BIRTHCOUNTRY;
    private HashMap<Criterion, String> criteria;

    private Adolescent lastPaired;

    public Adolescent(String lastname, String forename, String gender, LocalDate BIRTHDATE, String BIRTHCOUNTRY, HashMap<Criterion, String> criteria){
        this.lastname=lastname;
        this.forename=forename;
        this.gender=gender;
        this.BIRTHDATE=BIRTHDATE;
        this.BIRTHCOUNTRY=BIRTHCOUNTRY;
        this.criteria=criteria;
        this.lastPaired=null;
    }

    //Accesseurs
    public String getLastname() {
        return lastname;
    }
    public String getForename() {
        return forename;
    }
    public String getGender() {
        return gender;
    }
    public LocalDate getBIRTHDATE() {
        return BIRTHDATE;
    }
    public String getBIRTHCOUNTRY() {
        return BIRTHCOUNTRY;
    }
    public HashMap<Criterion, String> getCriteria() {
        return criteria;
    }

    //Mutateurs
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    public void setForename(String forename) {
        this.forename = forename;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setCriteria(HashMap<Criterion, String> criteria) {
        this.criteria = criteria;
    }

    public void setLastPaired(Adolescent lastPaired) {
        this.lastPaired = lastPaired;
    }

    //Equals (Généré, à vérifier/retoucher)
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (this.getClass() != obj.getClass())
            return false;
        Adolescent other = (Adolescent) obj;
        if (this.lastname == null) {
            if (other.lastname != null)
                return false;
        } else if (!lastname.equals(other.lastname))
            return false;
        if (this.forename == null) {
            if (other.forename != null)
                return false;
        } else if (!forename.equals(other.forename))
            return false;
        if (this.gender == null) {
            if (other.gender != null)
                return false;
        } else if (!gender.equals(other.gender))
            return false;
        if (this.BIRTHDATE == null) {
            if (other.BIRTHDATE != null)
                return false;
        } else if (!BIRTHDATE.equals(other.BIRTHDATE))
            return false;
        if (this.BIRTHCOUNTRY == null) {
            if (other.BIRTHCOUNTRY != null)
                return false;
        } else if (!BIRTHCOUNTRY.equals(other.BIRTHCOUNTRY))
            return false;
        if (this.criteria == null) {
            if (other.criteria != null)
                return false;
        } else if (!criteria.equals(other.criteria))
            return false;
        // if (this.lastPaired == null) { //Pas utilisable car boucle infini de equals
        //     if (other.lastPaired != null)
        //             return false;
        // } else if (!this.lastPaired.equals(other.lastPaired))
        //     return false;
        return true;
    }

    //Méthodes (à trier selon utilité)
    public boolean isCoherent(){ //Objectif : 1- Vérifier que toutes les valeurs de critères sont cohérentes 2- Que not())
        boolean coherency=false;

        if (logicalCriteria()){
            if(!(this.hasAnimal()&&this.isAllergic())){
                if(ToolBox.isAmong(this.BIRTHCOUNTRY, ToolBox.countryList)){
                    coherency=true;
                }
            }
        }
        return coherency;
    }

    //TO DO : Mettre ces 3 là en private
    public boolean hasAnimal(){
        return ToolBox.stringToBoolean(this.getCriteria().get(Criterion.HOST_HAS_ANIMAL));
    }
    public boolean isAllergic(){
        return ToolBox.stringToBoolean(this.getCriteria().get(Criterion.GUEST_ANIMAL_ALLERGY));
    }

    public boolean logicalCriteria(){//Vérifie la cohérence de la valeur : 1) "yes" ou "no" pour les booléens 2) un des valeurs connues pour les critères à réponses limitées
        //private 
        boolean logical=true;
        String value;
        for (Criterion c: this.criteria.keySet()){
            value=criteria.get(c);
            //TO DO : Choix => Supprimer valeurs de la Hashmap ou l'entrée
            if(!this.logicalCriterion(c, value)){
                this.criteria.put(c, ""); //Choix : Nullifier le critère, le rend équivalent à non rempli !
                logical=false; //Répété inutilement TO DO : Fix
            }
        }
        return logical;
    }

    //private //TO DO : A deplacer lors de l'écriture de l'import
    public boolean logicalCriterion(Criterion c, String value){
        boolean logical=true;
        if (c.getType()=='B'){
            // if(!((value.equals("yes"))||(value.equals("no")))){
            //     logical=false;
            // }
            if(!(ToolBox.isAmong(value,"yes","no"))){logical=false;}
        } else if (c==Criterion.GENDER){
            // if (!((value.equals("male"))||(value.equals("female"))||(value.equals("other")))){
            //     logical=false;
            // }
            if(!(ToolBox.isAmong(value, "male","female","other"))){logical=false;}
        }else if (c==Criterion.PAIR_GENDER){ //Null empêche de fusionner avec la partie supérieure
            // if (!((value.equals("male"))||(value.equals("female"))||(value.equals("other"))||(value.equals("null")))){
            //     logical=false;
            // }
            if(!(ToolBox.isAmong(value, "male","female","other",""))){logical=false;}
        }else if (c==Criterion.HISTORY){
            // if(!((value.equals("other"))||(value.equals("same"))||(value.equals("null")))){
            //     logical=false;
            // }
            if(!(ToolBox.isAmong(value, "other","same",""))){logical=false;}
        }else if((c==Criterion.GUEST_FOOD)||(c==Criterion.HOST_FOOD)){
            if(!(ToolBox.isAmong(value, "nonuts","vegetarian","nonuts,vegetarians","vegetarian,nonuts"))){logical=false;}
        }
        return logical;
    }

    public double compatibilityScore(Adolescent host, Adolescent guest){ //Utilisation de static pour améliorer la compréhension et permettre un caclcul qu'on parte de l'host ou du guest
        double[][] matriceCout=ToolBox.poidsCritères;
        double cS=ToolBox.poidsCritères[0][0];
        //Calcul genre
        cS+=this.genderCriteria(matriceCout[1],host);
        //Calcul age
        cS+=this.ageCriteria(matriceCout[2],host);
        //Calcul hobby
        cS+=this.hobbyCriteria(matriceCout[3],host);
        return cS;
    }

    public double genderCriteria(double[] genderCost, Adolescent host){ //private
        double gS=genderCost[0];

        String[] guestWishes=this.getGenderCriteria(); //0 est le GENDER, 1 est le PAIR_GENDER
        String[] hostWishes=host.getGenderCriteria();

        if((guestWishes[1].equals(""))||(guestWishes[1].equals(hostWishes[0]))){//Si le guest n'a pas de préférence ou qu'elle est remplie (on assume une normalisation des entrées)
            gS+=genderCost[1];
        }
        if((hostWishes[1].equals(""))||(hostWishes[1].equals(guestWishes[0]))){ //Si l'hôte n'a pas de  préférence ou qu'elle est remplie
            gS+=genderCost[1];
        }
        
        return gS;
    }

    public String[] getGenderCriteria(){ //0 le genre du concerné, 1 le genre souhaité par le concerné //private
        String[] genderCriteria=new String[2];
        genderCriteria[0]=this.getCriteria().get(Criterion.GENDER);
        genderCriteria[1]=this.getCriteria().get(Criterion.PAIR_GENDER);
        return genderCriteria;
    }

    public  double ageCriteria(double[] ageCost, Adolescent host){ //private
        double aS;
        long limit=(long) ageCost[0];
        if(ToolBox.dateRange(host.getBIRTHDATE(), this.getBIRTHDATE(), limit)){
            aS=ageCost[2];
        }else{
            aS=ageCost[1];
        }
        return aS;
    }


    public double hobbyCriteria(double[] hobbyCost, Adolescent host){ //private
        double hS=0.0;
        //
        List<String> guestHobby= Arrays.asList(this.criteria.get(Criterion.HOBBIES).split(","));
        List<String> hosttHobby= Arrays.asList(host.criteria.get(Criterion.HOBBIES).split(","));


        // int commonHobbys=0;
        
        for(String hobby: guestHobby){ //Pose le problème de la casse => void convertToLowerCase(String[] tab) ?
            if (hosttHobby.contains(hobby)){
                hS+=hobbyCost[0];
                // commonHobbys++;   
            }
        }
        
        if(((this.isFrench())||(host.isFrench()))&&(hS==0.0)){
            hS+=100;
        }
        
        return hS;
    }

    public boolean isFrench(){ //private
        return this.getBIRTHCOUNTRY().equals("FR");
    }
    

}