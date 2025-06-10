package mainIHM.controller;

import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.Node;


public class ImportController {

    @FXML
    private ListView<String> guestListView;

    @FXML
    private ListView<String> hostListView;

    @FXML
    private Button parcourirGuest; //parcourir fichiers

    @FXML
    private Button supprGuest; //icone poubelle

    @FXML
    private Button parcourirHost; //paroucrir fichiers

    @FXML
    private Button supprHost; //icone poubelle

    @FXML
    private Button menu;

    
    @FXML
    private void initialize() { //a retirer si pas utilisé
        
    }

    @FXML
    private void onParcourirGuest() {
        File fichier = showFileChooser();
        guestListView.getItems().add(fichier.getName());
    }

    @FXML
    private void onParcourirHost() {
        File fichier = showFileChooser();
        hostListView.getItems().add(fichier.getName());
    }

    @FXML
    private void onSupprGuest() {
        guestListView.getItems().remove(guestListView.getSelectionModel().getSelectedItem());
    }

    @FXML
    private void onSupprHost() {
        hostListView.getItems().remove(guestListView.getSelectionModel().getSelectedItem()); 
    }

    @FXML
    private void retour(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); //Nom du stage n'existant pas en fxml, le récupérer depuis l'event
        stage.close();
    }

    private File showFileChooser() {
        FileChooser fileChooser = new FileChooser();
        Stage currentStage = (Stage) menu.getScene().getWindow();
        return fileChooser.showOpenDialog(currentStage);
    }

    private void setGuestPath(MouseEvent e){

    }
    private void setHostPath(MouseEvent e){
    
    }

}