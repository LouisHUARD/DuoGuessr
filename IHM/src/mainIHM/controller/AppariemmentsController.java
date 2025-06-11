package mainIHM.controller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import main.Adolescent;
import main.Hungorithm;
import main.ImportExport;
import main.Main;
import main.Pair;
import main.Pairing;

import mainIHM.SceneManager;

public class AppariemmentsController {
    private String PATH = System.getProperty("user.dir") + File.separator + "res" + File.separator + "weight.csv";
    
    @FXML
    Button calculButton;

    @FXML
    Button backButton;

    @FXML
    Button exportButton;

    @FXML
    Button homeButton;

    @FXML
    Slider hobbiesSlider;

    @FXML
    Slider historySlider;
    
    @FXML
    Slider genderSlider;
    
    @FXML
    Slider foodSlider;
    
    @FXML
    Slider allergiesSlider;

    @FXML
    Label criteriaLabel;

    @FXML
    Label calculLabel;

    @FXML
    ListView<Pair> pairListView;

    @FXML
    private ImageView chargementImageView;



    // corriger les images
    // corriger les buttons
    public void initialize() {
        // Mettre les sliders en valeurs par défauts, adapter criteriaSlider pour que ça corresponde
        // CODE POO
        try {
            getSlidersValuesFromFile();
        } catch (IOException e) {
            e.printStackTrace();
        }

        updateCriteriaLabel();

        hobbiesSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            writeSlidersValuesToFile();
            updateCriteriaLabel();
        });

        historySlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            writeSlidersValuesToFile();
            updateCriteriaLabel();
        });

        genderSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            writeSlidersValuesToFile();
            updateCriteriaLabel();
        });

        foodSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            writeSlidersValuesToFile();
            updateCriteriaLabel();
        });

        allergiesSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            writeSlidersValuesToFile();
            updateCriteriaLabel();
        });

        chargementImageView.setVisible(false);
    }

    private void getSlidersValuesFromFile() throws IOException{
        Scanner scanner = new Scanner(new File(PATH));
        scanner.nextLine();
        hobbiesSlider.setValue(Double.valueOf(scanner.nextLine().split(";")[1]));
        historySlider.setValue(Double.valueOf(scanner.nextLine().split(";")[1]));
        genderSlider.setValue(Double.valueOf(scanner.nextLine().split(";")[1]));
        foodSlider.setValue(Double.valueOf(scanner.nextLine().split(";")[1]));
        allergiesSlider.setValue(Double.valueOf(scanner.nextLine().split(";")[1]));
        scanner.close();
    }

    private void writeSlidersValuesToFile() {
        try {
            FileWriter fw = new FileWriter(new File(PATH));
            String result = "Criterion;Weight\n" +
                                "HOBBIES;" + (int) hobbiesSlider.getValue() + "\n" +
                                "HISTORY;" + (int) historySlider.getValue() + "\n" +
                                "GENDER; " + (int) genderSlider.getValue() + "\n" +
                                "FOOD;" + (int) foodSlider.getValue() + "\n" + 
                                "ALLERGIES;" + (int) allergiesSlider.getValue();
            fw.write(result);
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateCriteriaLabel() {
        String hobbiesValue = "" + (int) hobbiesSlider.getValue();
        String historyValue = "" + (int) historySlider.getValue();
        String genderValue = "" + (int) genderSlider.getValue();
        String foodValue = "" + (int) foodSlider.getValue();
        String allergiesValue = "" + (int) allergiesSlider.getValue();
        
        criteriaLabel.setText("Hobbies : " + hobbiesValue + "\tAllergies : " + allergiesValue + 
        "\nHistory : " + historyValue + "\tRegime : " + foodValue + "\nGender : " + genderValue);    
    }

    public void pressedButtonCalcul(ActionEvent event) throws InterruptedException {
        pairListView.getItems().clear();
        // Afficher le GIF de chargement le temps du calcul
        chargementImageView.setVisible(true);
        // Récupérer les Adolescents
        ArrayList<Adolescent> hostAdolescents = new ArrayList<>(PairingController.hosts);

        ArrayList<Adolescent> guestAdolescents = new ArrayList<>(PairingController.guests); // on suppose qu'il sont dedans

        Main main = new Main();
        Pair[][] pairMatrix = main.makeAPairingMatrix(hostAdolescents, guestAdolescents);
        double[][] scoreMatrix = main.getTheScoreMatrix(pairMatrix);
        
        //Utiliser Hungorithm
        try {
            ArrayList<Integer[]> resultHungorithm =  Hungorithm.hungorithm(scoreMatrix);
            
            for (Integer[] lig: resultHungorithm) {
                    pairListView.getItems().add(pairMatrix[lig[0]][lig[1]]);
            }
            // Enlever le GIF
            Thread.sleep(2000);
            chargementImageView.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void pressButtonExport(ActionEvent event) {
        // Récupérer les Pairs de la listView, les transformers en Pairing
        // Call exportPairing
        ImportExport impexp = new ImportExport();
        ObservableList<Pair> obsList = pairListView.getItems();
        ArrayList<Pair> aryList = new ArrayList<>(obsList);
        Pairing pairing = new Pairing(LocalDate.now(), obsList.get(0).getGuest().getBIRTHCOUNTRY(), obsList.get(0).getHost().getBIRTHCOUNTRY(), aryList);
        impexp.exportPairing(pairing);

        //Main.history.historique.get(pairing.getPairingDate().getYear()).add(pairing);
        //Main.history.historique.saveHistoric();
    }

    public void pressedButtonHome(ActionEvent event) throws IOException { 
        SceneManager.switchScene("Acceuil");
    }

    public void pressButtonBack(ActionEvent event) throws IOException {
        SceneManager.switchScene("Pairing");
    }
}
