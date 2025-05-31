package main;

import java.util.ArrayList;

import main.exceptions.MatriceException;

public class Hungorithm {
    private double[][] pairMatrix;    
    private ArrayList<Integer> coveredCols;
    private ArrayList<Integer> coveredLines;
    private ArrayList<Integer[]> zeroPrimes;


    public Hungorithm(double[][] pairMatrix) throws MatriceException{
        this.pairMatrix=pairMatrix;
        
        if(!this.validMatrix()){throw new MatriceException("Matrice non carrée !");}

        this.coveredCols=new ArrayList<>();
        this.coveredLines=new ArrayList<>();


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
        while (!this.allColumnCovered()) {

        }



    }

    public boolean allColumnCovered(){
        return this.pairMatrix[0].length==this.coveredCols.size();
    }

    public static void main(String[] args){
        double[][] pairing=new double[][]{{17,15,9,5,12},{16,16,10,5,10},{12,15,14,11,5},{4,8,14,17,13},{13,9,8,12,17}};
        try{
            Hungorithm hg=new Hungorithm(pairing);

            System.out.println("Pré-setup");
            hg.printMatrix();
            hg.initialMatrixReduction();;
            System.out.println("Post-setup");
            hg.printMatrix();
            hg.selection0();
            System.out.println("Lignes à couvrir : "+hg.coveredLines.toString());
            System.out.println("Colonnes à couvrir : "+hg.coveredCols.toString());
        }catch(MatriceException ex){
            System.out.println(ex.getMessage());
        }



    }

    public void printMatrix(){
        double[][] matrix=this.pairMatrix;
        for(int lig=0; lig<matrix.length; lig++){
            for(int col=0; col<matrix[0].length; col++){
                String cell="";
                if((matrix[lig][col]>9)||(matrix[lig][col]<-9)){
                    cell="|"+matrix[lig][col]+"|";
                }else{
                    cell="| "+matrix[lig][col]+"|";
                }
                System.out.print(cell);
            }
            System.out.print('\n');
            for(int cpt=0;cpt<matrix.length*6; cpt++){
                System.out.print("-");
            }
            System.out.print('\n');
        }
    } 

    public void selection0(){
        for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
            for(int col=0; col<this.pairMatrix[0].length; col++){
                if(this.pairMatrix[ligne][col]==0.0){
                    if((!(this.coveredLines.contains(ligne)))&&(!(this.coveredCols.contains(col)))){
                        this.coveredLines.add(ligne);
                        this.coveredCols.add(col);
                    }

                }
            }
        }
    }

    public void selection0nonCouverts(){
        for(int col: coveredCols){
            for(int ligne=0; ligne<this.pairMatrix.length; ligne++){
                if(this.pairMatrix[ligne][col]==0){
                    this.zeroPrimes.add(new Integer[]{ligne,col});

                }
            }
        }
    }

}
