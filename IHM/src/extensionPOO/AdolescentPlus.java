package extensionPOO;

import java.util.ArrayList;
import java.util.HashMap;

import main.*;
import main.enums.Criterion;


public class AdolescentPlus extends Adolescent{
    
    private AdolescentPlus presetPaired;
    private ArrayList<AdolescentPlus> forbiddenFromPaired;

    private static double[][] matrixPoids = 
    private final String PATHPOIDSCSV = ImportExport.getPath() + "poids.csv";
    private final String PATHWEIGHTCSV = ImportExport.getPath() + "weight.csv";

    public AdolescentPlus(String lastname, String forename, String gender, String BIRTHDATE, String BIRTHCOUNTRY, HashMap<Criterion, String> criteria){
        super(lastname, forename, gender, BIRTHDATE, BIRTHCOUNTRY, criteria);
        this.presetPaired=null;
        this.forbiddenFromPaired=new ArrayList<>();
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

    public double compatibilityScore(AdolescentPlus host) {
        //double res = super.compatibilityScore(host);
        File f = new File(PATHPOIDSCSV)
        
        
        
        
        
        
        
        if(this.forbiddenFromPaired.contains(host)){
            res+=Double.MAX_VALUE;
        }

        return res;
    }

}
