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

    public double compatibilityScore(Adolescent other){
        double[][] matriceCout=ToolBox.matriceCout;
        double cS=0.0;
        //Calcul genre
        cS+=this.genderCriteria(matriceCout[0], other);
        //Calcul age
        cS+=this.ageCriteria(matriceCout[1], other);
        //Calcul hobby
        cS+=this.hobbyCriteria(matriceCout[2], other);
        return cS;
    }

    private double genderCriteria(double[] genderCost, Adolescent other){
        double gS=0.0;

        return gS;
    }

    private double ageCriteria(double[] ageCost, Adolescent other){
        double aS=0.0;

        return aS;
    }

    private double hobbyCriteria(double[] hobbyCost, Adolescent other){
        double hS=0.0;

        return hS;
    }

    private boolean isFrench(){
        return this.getBIRTHCOUNTRY().equals("FRANCE");
    }
    

}