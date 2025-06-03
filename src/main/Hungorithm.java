package main;

import java.util.ArrayList;
import java.util.Collections;

public class Hungorithm {
    private double[][] pairMatrix;    
    private ArrayList<Integer> coveredCols;//Utilisées pour marquer les lignes ou colonnes contenant des zeros sélections
    private ArrayList<Integer> coveredLines;

    private ArrayList<Integer> colsBarrees;//Utilisées pour les "étapes 2 et 3" de la vidéo 
    private ArrayList<Integer> lignesBarres;

    //Pour les étapes 2 et 3
    private ArrayList<Integer> colsMarquees;
    private ArrayList<Integer> linesMarquees;

    private int nbZeroSelec;

    private ArrayList<Double> casesNonBarrees;

    private int[][] zeroMatrix; 
    //1 est 0 sélectionné dans la vidéo
    //2 est 0 barré dans la vidéo
    //3 est épargné par les lignes barrées dans la vidéo
    //4 est l'intersection de deux lignes dans la vidéo

    public Hungorithm(double[][] pairMatrix) throws MatriceException{
        this.pairMatrix=pairMatrix;
        
        if(!this.validMatrix()){throw new MatriceException("Matrice non carrée !");}

        this.nbZeroSelec=0;

        this.zeroMatrix=new int[pairMatrix.length][pairMatrix[0].length];


        this.colsBarrees=new ArrayList<>();
        this.lignesBarres=new ArrayList<>();

        this.linesMarquees=new ArrayList<>();
        this.colsMarquees=new ArrayList<>();

        this.coveredCols=new ArrayList<>();
        this.coveredLines=new ArrayList<>();

        this.casesNonBarrees=new ArrayList<>();
    }


    public void initialMatrixReduction(){
        this.normalizeLines();
        this.normalizeCols();
    }

    public void normalizeLines(){
        double min;
        for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
            min=this.pairMatrix[ligne][0];
            for(int col=0; col<pairMatrix[0].length; col++){
                if(this.pairMatrix[ligne][col]<min){
                    min=pairMatrix[ligne][col];
                }
            }

            for(int col=0; col<pairMatrix[0].length; col++){
                pairMatrix[ligne][col]-=min;
            }
        }
    }

    public void normalizeCols(){
        double min;
        for(int col=0; col<this.pairMatrix[0].length; col++){
            min=this.pairMatrix[0][col];
            for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
                if(this.pairMatrix[ligne][col]<min){
                    min=this.pairMatrix[ligne][col];
                }
            }

            for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
                this.pairMatrix[ligne][col]-=min;
            }
        }
    }


    public boolean validMatrix(){//Vérifie que la matrice est carrée
        if(this.pairMatrix!=null){
            return this.pairMatrix.length==this.pairMatrix[0].length;
        }
        return false;
    }

    public void hungorithm(){
        this.initialMatrixReduction();
        this.selection0();
        do{
            this.nbZeroSelec=0;
            // his.selection0();

        }while(!enoughZeroes());



    }

    public boolean enoughZeroes(){
        return this.nbZeroSelec==this.pairMatrix.length;
    }

    public static void main(String[] args){
        double[][] pairing=new double[][]{{17,15,9,5,12},{16,16,10,5,10},{12,15,14,11,5},{4,8,14,17,13},{13,9,8,12,17}};
        try{
            Hungorithm hg=new Hungorithm(pairing);

            System.out.println("Pré-setup");
            hg.printMatrix(hg.pairMatrix);
            hg.initialMatrixReduction();;
            System.out.println("Post-setup");
            hg.printMatrix(hg.pairMatrix);
            hg.selection0();
            System.out.println("Lignes à couvrir : "+hg.coveredLines.toString());
            System.out.println("Colonnes à couvrir : "+hg.coveredCols.toString());
            System.out.println("Matrice des 0 : ");
            hg.printMatrix(hg.zeroMatrix);
            System.out.println("Barrage des 0 non sélectionnés : ");
            hg.selection0barre();
            hg.printMatrix(hg.zeroMatrix);
            hg.stepA();
            System.out.println(hg.linesMarquees);
            hg.stepB();
            System.out.println(hg.colsMarquees)  ;
            hg.stepC();
            System.out.println(hg.linesMarquees);
            hg.barrerLignesEtCols();
            System.out.println(hg.lignesBarres);
            System.out.println(hg.colsBarrees);
            hg.majMatrixZero();
            hg.printMatrix(hg.zeroMatrix);


        }catch(MatriceException ex){
            System.out.println(ex.getMessage());
        }



    }

    public String printMatrix(double[][] matrix){
        StringBuilder sb=new StringBuilder();
        String cell;
        for(int lig=0; lig<matrix.length; lig++){
            for(int col=0; col<matrix[0].length; col++){
                cell="";
                if((matrix[lig][col]>9)||(matrix[lig][col]<-9)){
                    cell="|"+matrix[lig][col]+"|";
                }else{
                    cell="| "+matrix[lig][col]+"|";
                }
                sb.append(cell);
            }
            sb.append("\n");
            for(int cpt=0;cpt<matrix.length*6; cpt++){
                sb.append("-");
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public void printMatrix(int[][] matrix){
        StringBuilder sb=new StringBuilder();
        for(int ligne=0; ligne<matrix.length; ligne++){
            sb.append("|");
            for(int col=0; col<matrix[0].length; col++){
                sb.append(""+matrix[ligne][col]);
                sb.append("|");
            }
            sb.append('\n');
            for(int cpt=0;cpt<matrix.length+6; cpt++){
                sb.append("-");
            }
            sb.append('\n');
        }
        System.out.println(sb.toString());
    }

    public void selection0(){
        for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
            for(int col=0; col<this.pairMatrix[0].length; col++){
                if(this.pairMatrix[ligne][col]==0.0){
                    if((!(this.coveredLines.contains(ligne)))&&(!(this.coveredCols.contains(col)))){
                        this.coveredLines.add(ligne);
                        this.coveredCols.add(col);
                        this.zeroMatrix[ligne][col]=1;
                        this.nbZeroSelec++;
                    }//Dans la vidéo, il est préconisé de commencer par la ligne ayant le moins de 0

                }
            }
        }
    }

    public void selection0barre(){
        for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
            for(int col=0; col<this.pairMatrix[0].length; col++){
                if((this.pairMatrix[ligne][col]==0)&&(this.zeroMatrix[ligne][col]!=1)){
                    this.zeroMatrix[ligne][col]=2;
                }
            }
        }
    }

    public void stepA(){
        for(int cpt=0; cpt<this.pairMatrix.length; cpt++){
            if(!this.coveredLines.contains(cpt)){
                if(!this.linesMarquees.contains(cpt)){
                    this.linesMarquees.add(cpt);
                }
            }
        }
    }

    public boolean stepB(){
        boolean aModifie=false;
        for(Integer ligne: this.linesMarquees){
            for(int col=0; col<this.pairMatrix[0].length; col++){
                if(this.zeroMatrix[ligne][col]==2){
                    if(!this.colsMarquees.contains(col)){
                        this.colsMarquees.add(col);
                        aModifie=true;
                    }
                }
            }
        }
        return aModifie;

    }

    public boolean stepC(){
        boolean aModifie=false;
        for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
            for (Integer col : this.colsMarquees) { //Un while serait plus efficace
                if(this.zeroMatrix[ligne][col]==1){
                    if(!this.linesMarquees.contains(ligne)){
                        this.linesMarquees.add(ligne);
                        aModifie=true;
                    }
                }
            }
        }
        return aModifie;
    }

    public void barrerLignesEtCols(){
        for(int cpt=0; cpt<this.pairMatrix.length; cpt++){
            if(!this.linesMarquees.contains(cpt)){this.lignesBarres.add(cpt);}
            if(this.colsMarquees.contains(cpt)){this.colsBarrees.add(cpt);}//addAll
        }
    }

    public void majMatrixZero(){
        for(int ligne=0; ligne<this.zeroMatrix.length; ligne++){
            for(int col=0; col<this.zeroMatrix[0].length; col++){
                if(zeroMatrix[ligne][col]==0){
                    if(!((this.lignesBarres.contains(ligne))||(this.colsBarrees.contains(col)))){
                        zeroMatrix[ligne][col]=3;//Epargnees par les barres
                        this.casesNonBarrees.add(this.pairMatrix[ligne][col]);
                    }else{
                        if ((this.lignesBarres.contains(ligne))&&(this.colsBarrees.contains(col))){
                            zeroMatrix[ligne][col]=4;//A l'intersection de barres
                        }
                    }
                }
                    
            }
        }
    }

    public double getMinNonBarre(){
        return Collections.min(this.casesNonBarrees);
    }

    //TODO Idée chronophage :
    // public class Cell{
    //     private double score;
    //     private boolean nulle;
    //     private boolean selectionnee;
    //     private boolean 
    // }

}

