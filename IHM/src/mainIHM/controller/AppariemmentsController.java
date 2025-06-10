package mainIHM.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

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

//TODO : rajouter les images due prédéfini et contraignantes
// TODO : discuter de la structure des src d'IHM
public class AppariemmentsController {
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

    // Une choiceBox de quoi ? de String ? de File ? 
    // @FXML
    // ChoiceBox<> choiceBox;

    // Il faut :    un listener par slider avec criteria label // OK
    //              un listener entre calculButton et calculLabel pour le montrer que au clic et pendant la temps du calcul



    // TODO : SLIDERS lien fichier 
    // corriger les images
    // corriger les buttons
    // choicebox ?
    public void initialize() {
        System.out.println(System.getProperty("user.dir"));
        // Mettre les sliders en valeurs par défauts, adapter criteriaSlider pour que ça corresponde
        // CODE POO
        updateCriteriaLabel();

        hobbiesSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            updateCriteriaLabel();
        });

        chargementImageView.setVisible(false);
    }

    private void updateCriteriaLabel() {
        String hobbiesValue = "" + hobbiesSlider.getValue();
        String historyValue = "" + historySlider.getValue();
        String genderValue = "" + genderSlider.getValue();
        String foodValue = "" + foodSlider.getValue();
        String allergiesValue = "" + allergiesSlider.getValue();
        
        criteriaLabel.setText("Hobbies : " + hobbiesValue + "\tAllergies : " + allergiesValue + 
        "\nHistory : " + historyValue + "\tRegime : " + foodValue + "\nGender : " + genderValue);    
    }

    public void pressedButtonCalcul(ActionEvent event) throws InterruptedException {
        // Afficher le GIF de chargement le temps du calcul
        chargementImageView.setVisible(true);
        // Récupérer les Adolescents
        ArrayList<Adolescent> hostAdolescents = new ArrayList<>();
        ArrayList<Adolescent> guestAdolescents = new ArrayList<>(); // on suppose qu'il sont dedans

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
        //ArrayList<Adolescent> adoList = new ArrayList<>(impexp.importAdolescents(null)); // TODO : Trouver comment récup les Ados de la page précédente
        // Utiliser hungorithm et les envoyer dans la ListView // TODO : Comment on utilise hungorithm pour définir les paires ?
    }

    public void pressButtonExport(ActionEvent event) {
        // Récupérer les Pairs de la listView, les transformers en Pairing
        // Call exportPairing
        ImportExport impexp = new ImportExport();
        ObservableList<Pair> obsList = pairListView.getItems();
        ArrayList<Pair> aryList = new ArrayList<>(obsList);
        Pairing pairing = new Pairing(LocalDate.now(), obsList.get(0).getGuest().getBIRTHCOUNTRY(), obsList.get(0).getHost().getBIRTHCOUNTRY(), aryList);
        impexp.exportPairing(pairing);
    }

    public void pressedButtonHome(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../../../fxml/accueil.fxml")); // Le chemin est surement pas bon
        Parent root = loader.load();
        Stage stage = (Stage) backButton.getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void pressButtonBack(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../../../fxml/pairing.fxml")); // Le chemin est surement pas bon
        Parent root = loader.load();
        Stage stage = (Stage) backButton.getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
