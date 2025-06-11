package mainIHM.controller;

import extensionPOO.AdolescentPlus;
import javafx.beans.Observable;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import main.Pair;

public class ListeController {
    @FXML
    private ListView<Pair> listesPaires;
    @FXML
    private ListView<AdolescentPlus> listesEnnemies;
    @FXML
    private Button deletePair;
    @FXML
    private Button deleteEnnemy;
    @FXML
    public Label labelSelec;

    public static ObservableList<Pair> pairs;

    public static ObservableList<AdolescentPlus> ennemyList;

    private static AdolescentPlus selected;

    public void initialize(){
        this.setLabelSelecText("test");

        // if(PairingController.selectedGuest!=null){
        //     labelSelec.setText(PairingController.selectedGuest.toStringName());
        // }else{
        // }
    }

    public void setLabelSelecText(String text) {
        if (labelSelec != null) {
            labelSelec.setText(text);
        }
    }


}
