package extensionPOO;

import java.util.ArrayList;
import java.util.HashMap;

import main.*;
import main.enums.Criterion;


public class AdolescentPlus extends Adolescent{
    
    private AdolescentPlus presetPaired;
    private ArrayList<AdolescentPlus> forbiddenFromPaired;
    HashMap<String,Double> valuePerCriterion;
    //private static double[][] matrixPoids = ImportExportPlus.importPoidsFromCSV();
    HashMap<String,Double> weightPerCriterion;

    public AdolescentPlus(String lastname, String forename, String gender, String BIRTHDATE, String BIRTHCOUNTRY, HashMap<Criterion, String> criteria){
        super(lastname, forename, gender, BIRTHDATE, BIRTHCOUNTRY, criteria);
        this.presetPaired=null;
        this.forbiddenFromPaired=new ArrayList<>();
        this.valuePerCriterion = new HashMap<>();
        this.weightPerCriterion =ImportExport.importWeightValues(); 
    }

    public void addForbidden(AdolescentPlus ado){
        if(!this.forbiddenFromPaired.contains(ado)){
            this.forbiddenFromPaired.add(ado);
        }
    }
    public void removeForbidden(AdolescentPlus ado){
        this.forbiddenFromPaired.remove(ado);
    }
    public ArrayList<AdolescentPlus> getForbiddenFromPaired() {
        return forbiddenFromPaired;
    }

    public void setPresetPaired(AdolescentPlus presetPaired) {
        this.presetPaired = presetPaired;
    }
    public AdolescentPlus getPresetPaired() {
        return presetPaired;
    }
    public void removePreset(){
        this.presetPaired=null;
    }

    public static ArrayList<AdolescentPlus> expandAdolescents(ArrayList<Adolescent> ados){
        ArrayList<AdolescentPlus> res=new ArrayList<>();
        for(Adolescent ado: ados){
            AdolescentPlus a=new AdolescentPlus(ado.getLastname(), ado.getForename(), ado.getGender(), ado.getBIRTHDATE(), ado.getBIRTHCOUNTRY(), ado.getCriteria());
            res.add(a);
        }
        return res;
    }
    
    public HashMap<String, Double> compatibilityScore(AdolescentPlus host) {
        //double res = super.compatibilityScore(host);
        
        double res=ToolBox.poidsCritères[0][0];
        
        double[][] matriceCout=ToolBox.poidsCritères;
        if((this.isCoherent())&&(host.isCoherent())){ 
            this.valuePerCriterion.put("GENDER", this.genderCriteria(matriceCout[1],host));            
            this.valuePerCriterion.put("AGE", this.ageCriteria(matriceCout[2], host));
            this.valuePerCriterion.put("HOBBIES", this.hobbyCriteria(matriceCout[3], host));
            this.valuePerCriterion.put("ANIMAL", this.animalCriteria(host));
            this.valuePerCriterion.put("FOOD", this.foodCriteria(host));
            this.valuePerCriterion.put("HISTORY", this.historyCriteria(host));

        }else{
            this.valuePerCriterion.put("GENDER", (ToolBox.poidsCritères[0][1])*100);
            this.valuePerCriterion.put("AGE", (ToolBox.poidsCritères[0][1])*100);
            this.valuePerCriterion.put("HOBBIES", (ToolBox.poidsCritères[0][1])*100);
            this.valuePerCriterion.put("ANIMAL", (ToolBox.poidsCritères[0][1])*100);
            this.valuePerCriterion.put("FOOD", (ToolBox.poidsCritères[0][1])*100);
            this.valuePerCriterion.put("HISTORY", (ToolBox.poidsCritères[0][1])*100);
        }
        
        for (String s: this.valuePerCriterion.keySet()) {
            res += this.valuePerCriterion.get(s) * (1 + this.weightPerCriterion.get(s));
        }
        
        double scoreFinal=0.0;
        for(String critere : valuePerCriterion.keySet()){
            scoreFinal+=valuePerCriterion.get(critere);
        }
        valuePerCriterion.put("TOTAL",scoreFinal);

        if(this.forbiddenFromPaired.contains(host)){
            valuePerCriterion.put("TOTAL",1000.0);
        }

        return valuePerCriterion;
    }

}
