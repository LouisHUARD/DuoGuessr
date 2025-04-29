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
    public boolean isCoherent(){ //Objectif : 1- Vérifier que toutes les valeurs de critères sont cohérentes 2- Que not()
        boolean coherency=false;
        boolean dogOwned;
        boolean dogAllergy;

        if (logicalValues()&&(!(dogAllergy&&dogOwned))){
            coherency=true;
        }

        return coherency;
    }

    private boolean logicalValues(){
        boolean logical=true; 
        for (Criterion c: this.criteria.keySet()){
            String value=criteria.get(c);
            if (c.getType()=='B'){
                if(!((value.equalsIgnoreCase("yes"))||(value.get(c).equalsIgnoreCase("no")))){
                    logical=false;
                }
            } else if (){

            }
        }
        return logical;
    }
    

    private boolean stringToBoolean(String value){ //Mal placée // Assume que le stringEstValide
        boolean resultat;
        if(value.equals("yes"))||(value.get(c).equals("no")){
            
        }
        return resultat;
    }

}