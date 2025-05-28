package main;

import java.util.ArrayList;

public class Hungorithm {
    private double[][] pairMatrix;    
    private ArrayList<Integer> colonnesCouvertes;
    private ArrayList<Integer> lignesCouvertes;

    public Hungorithm(double[][] pairMatrix){
        this.pairMatrix=pairMatrix;
        this.colonnesCouvertes=new ArrayList<>();
        this.lignesCouvertes=new ArrayList<>();
    }

    public void setupMatrix(){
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

    // public static void reduceFromLine(double[] line, double min){
    //     for (double d: line){
    //         System.out.println("d avant : "+d);
    //         d=d-min;
    //         System.out.println("d après : "+d);
    //     }
    // }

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

        // for(int col=0; col<pairMatrix[0].length; col++){
        //     for(int ligne=0; ligne<pairMatrix.length; ligne++){
        //         pairMatrix[ligne][col]-=min;
        //     }
        // }
    }

    // public static double getMinCostLine(double[] ligne){
    //     double min=ligne[0];//Un if inutile au début 
    //     for(double d : ligne){
    //         if(d<min){
    //             min=d;
    //         }
    //     }
    //     return min;
    // }

    public boolean validMatrix(){//Vérifie que la matrice est carrée
        if(this.pairMatrix!=null){
            return this.pairMatrix.length==this.pairMatrix[0].length;
        }
        return false;
    }

    public void hungorithm(){
        if(this.validMatrix()){
            this.setupMatrix(this.pairMatrix);
        }
    }

    public static void main(String[] args){
        double[][] pairing=new double[][]{{17,15,9,5,12},{16,16,10,5,10},{12,15,14,11,5},{4,8,14,17,13},{13,9,8,12,17}};

        Hungorithm hg=new Hungorithm(pairing);

        System.out.println("Pré-setup");
        hg.printMatrix();
        hg.setupMatrix();;
        System.out.println("Post-setup");
        hg.printMatrix();
        hg.selection0();
        System.out.println("Lignes à couvrir : "+hg.lignesCouvertes.toString());
        System.out.println("Colonnes à couvrir : "+hg.lignesCouvertes.toString());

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
                    if((!(this.lignesCouvertes.contains(Integer.valueOf(ligne))))&&(!(this.colonnesCouvertes.contains(Integer.valueOf(col))))){
                        lignesCouvertes.add(Integer.valueOf(ligne));
                        colonnesCouvertes.add(Integer.valueOf(col));
                    }
                }
            }
        }
    }
}
