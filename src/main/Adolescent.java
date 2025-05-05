package main;

import java.time.LocalDate;
import java.util.HashMap;


public class Adolescent {
    private String lastname;
    private String forename;
    private String gender;
    private final LocalDate BIRTHDATE;
    private final String BIRTHCOUNTRY;
    private HashMap<Criterion, String> criteria;

    public Adolescent(String lastname, String forename, String gender, LocalDate BIRTHDATE, String BIRTHCOUNTRY, HashMap<Criterion, String> criteria){
        this.lastname=lastname;
        this.forename=forename;
        this.gender=gender;
        this.BIRTHDATE=BIRTHDATE;
        this.BIRTHCOUNTRY=BIRTHCOUNTRY;
        this.criteria=criteria;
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

    //Equals (Généré, à vérifier/retoucher)
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Adolescent other = (Adolescent) obj;
        if (lastname == null) {
            if (other.lastname != null)
                return false;
        } else if (!lastname.equals(other.lastname))
            return false;
        if (forename == null) {
            if (other.forename != null)
                return false;
        } else if (!forename.equals(other.forename))
            return false;
        if (gender == null) {
            if (other.gender != null)
                return false;
        } else if (!gender.equals(other.gender))
            return false;
        if (BIRTHDATE == null) {
            if (other.BIRTHDATE != null)
                return false;
        } else if (!BIRTHDATE.equals(other.BIRTHDATE))
            return false;
        if (BIRTHCOUNTRY == null) {
            if (other.BIRTHCOUNTRY != null)
                return false;
        } else if (!BIRTHCOUNTRY.equals(other.BIRTHCOUNTRY))
            return false;
        if (criteria == null) {
            if (other.criteria != null)
                return false;
        } else if (!criteria.equals(other.criteria))
            return false;
        return true;
    }

    //Méthodes (à trier selon utilité)
    public boolean isCoherent(){ //Objectif : 1- Vérifier que toutes les valeurs de critères sont cohérentes 2- Que not())
        boolean coherency=false;
        boolean dogOwned;
        boolean dogAllergy;
        if (logicalValues()){
            dogAllergy=ToolBox.stringToBoolean(this.getCriteria().get(Criterion.GUEST_ANIMAL_ALLERGY));
            dogOwned=ToolBox.stringToBoolean(this.getCriteria().get(Criterion.HOST_HAS_ANIMAL)); //TO DO: essayer de raccourcir
            if(!(dogAllergy&&dogOwned)){
                coherency=true;
            }
        }
        return coherency;
    }

    private boolean logicalValues(){//Vérifie la cohérence de la valeur : 1) "yes" ou "no" pour les booléens 2) un des valeurs connues pour les critères à réponses limitées
        boolean logical=true; 
        String value;
        for (Criterion c: this.criteria.keySet()){
            value=criteria.get(c);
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
                if(!(ToolBox.isAmong(value, "male","female","other","null"))){logical=false;}
            }else if (c==Criterion.HISTORY){
                // if(!((value.equals("other"))||(value.equals("same"))||(value.equals("null")))){
                //     logical=false;
                // }
                if(!(ToolBox.isAmong(value, "other","same","null"))){logical=false;}
            }else if((c==Criterion.GUEST_FOOD)||(c==Criterion.HOST_FOOD)){
                if(!(ToolBox.isAmong(value, "nonuts","vegetarian","nonuts,vegetarians","vegetarian,nonuts"))){logical=false;}
            }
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

    private double genderCriteria(double[] genderCost, Adolescent host){
        double gS=genderCost[0];

        String[] guestWishes=this.getGenderCriteria(); //0 est le GENDER, 1 est le PAIR_GENDER
        String[] hostWishes=host.getGenderCriteria();

        if(!(guestWishes[1].equals("null"))&&(guestWishes[1].equals(hostWishes[0]))){//Si le guest a une préférence est qu'elle est remplie (on assume une normalisation des entrées)
            gS+=genderCost[1];
        }
        if(!(hostWishes[1].equals("null"))&&(genderCriteria[0][1].equals(genderCriteria[1][0]))){ //Si l'hôte a une préférence et qu'elle est remplie
            gS+=genderCost[1];
        }
        
        return gS;
    }

    private String[] getGenderCriteria(){ //0 le genre du concerné, 1 le genre souhaité par le concerné
        String[] genderCriteria=new String[2];
        genderCriteria[0]=this.getCriteria().get(Criterion.GENDER);
        genderCriteria[1]=this.getCriteria().get(Criterion.PAIR_GENDER);
        return genderCriteria;
    }

    private static double ageCriteria(double[] ageCost, Adolescent host, Adolescent guest){
        double aS;
        long limit=(long) ageCost[0];
        if(ToolBox.dateRange(host.getBIRTHDATE(), guest.getBIRTHDATE(), limit)){
            aS=ageCost[2];
        }else{
            aS=ageCost[1];
        }
        return aS;
    }


    private static double hobbyCriteria(double[] hobbyCost, Adolescent other){
        double hS=0.0;
        //
        return hS;
    }

    private boolean isFrench(){
        return this.getBIRTHCOUNTRY().equals("FRANCE");
    }
    

}