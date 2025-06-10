package mainIHM.controller;

import java.io.File;

import extensionPOO.AdolescentPlus;
import javafx.beans.binding.BooleanBinding;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ToggleButton;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.ImportExport;
import mainIHM.SceneManager;

public class PairingController {
        @FXML private Label infoGuest;
        @FXML private Label infoHost;

        @FXML private ListView<AdolescentPlus> listeGuest;
        @FXML private ListView<AdolescentPlus> listeHost;

        @FXML private ToggleButton forceLink;
        @FXML private ToggleButton preventLink;
        
        @FXML private Button goToMenu;
        @FXML private Button importFile;
        @FXML private Button guestCan;
        @FXML private Button hostCan;
        
        public static ObservableList<AdolescentPlus> guests=FXCollections.observableArrayList();
        public static ObservableList<AdolescentPlus> hosts=FXCollections.observableArrayList();

        public static String guestImportPath="";
        public static String hostImportPath="";

        private AdolescentPlus selectedGuest;
        private AdolescentPlus selectedHost;

        public void initialize() {
                System.out.println("Initialisation...");
                ImportExport ie=new ImportExport();
                String importPath=System.getProperty("user.dir")+File.separator+"demo"+File.separator+"src"+File.separator+"main"+File.separator+"java"+File.separator+"test"+File.separator+"guests.csv";


                guests.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(importPath)));

                infoGuest.setText("");
                infoHost.setText("");


                listeGuest.setItems(guests);
                // listeHost.getItems().addAll(FXCollections.observableArrayList(hosts));  

                listeGuest.getSelectionModel().getSelectedItems().addListener(new ChangeListAdoGuest());

                
                //Permet d'activer le bouton uniquement si un item est selectionné de chaque
                BooleanBinding guestNotSelected = listeGuest.getSelectionModel().selectedItemProperty().isNull();
                BooleanBinding hostNotSelected = listeHost.getSelectionModel().selectedItemProperty().isNull();
                preventLink.disableProperty().bind(
                        guestNotSelected.or(hostNotSelected)
                );
                forceLink.disableProperty().bind(
                        guestNotSelected.or(hostNotSelected)
                );
        }
   
        class ChangeListAdoGuest implements ListChangeListener<AdolescentPlus> {
                public void onChanged(Change<? extends AdolescentPlus> report) {
                        AdolescentPlus selected=listeGuest.getSelectionModel().getSelectedItem();
                        infoGuest.setText(selected.toStringLong());
                }
        }
        class ChangeListAdoHost implements ListChangeListener<AdolescentPlus>{
                public void onChanged(Change<? extends AdolescentPlus> report){
                        AdolescentPlus selected=listeHost.getSelectionModel().getSelectedItem();
                        infoHost.setText(selected.toStringLong());
                }
        }


        //Toogles
        public void toggleGestionForce(ActionEvent event){
                if(forceLink.isSelected()){
                        System.out.println("Selectionné");
                }else{
                        listeGuest.getSelectionModel().getSelectedItem().removePreset();
                        listeHost.getSelectionModel().getSelectedItem().removePreset();
                }
        }


        public void deleteGuest(ActionEvent event) {
                if(listeGuest.getSelectionModel().getSelectedItem()!=null){
                        guests.remove(listeGuest.getSelectionModel().getSelectedItem());
                        System.out.println("Guest supprimé");
                        if(listeGuest.getSelectionModel().getSelectedItem()==null){
                                infoGuest.setText("");
                        }
                }
        }
        public void deleteHost(ActionEvent event) {
                if(listeHost.getSelectionModel().getSelectedItem()!=null){
                        hosts.remove(listeHost.getSelectionModel().getSelectedItem());
                        System.out.println("Host supprimé");
                        if(listeHost.getSelectionModel().getSelectedItem()==null){
                                infoHost.setText("");
                        }
                }
        }

        //Pop-UP
        public void openImport(ActionEvent event){
                // try{
                //         FXMLLoader loader=new FXMLLoader(getClass().getResource("importExport.fxml"));
                //         Parent root=loader.load();

                //         Stage stage=new Stage();
                //         stage.setTitle("Imports");
                //         Scene scene=new Scene(root);
                //         stage.initModality(Modality.APPLICATION_MODAL);
                //         stage.setResizable(false);
                //         stage.setScene(scene);
                //         stage.show();
                // }catch(Exception e){
                //         System.out.println("Impossible de trouver le fichier XML");
                // }
                SceneManager.switchPopup("Import");
        }

        //
        public void switchToCalc(ActionEvent event){

        }
        
        public void switchToMenu(ActionEvent event){
        
        }
}
