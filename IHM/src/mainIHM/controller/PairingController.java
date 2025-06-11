package mainIHM.controller;

import java.io.File;

import extensionPOO.AdolescentPlus;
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
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.ImportExport;
import mainIHM.SceneManager;



public class PairingController {
        @FXML private Label infoGuest;
        @FXML private Label infoHost;

        @FXML private ListView<AdolescentPlus> listeGuest;
        @FXML private ListView<AdolescentPlus> listeHost;

        @FXML private Button forceLink;
        @FXML private Button preventLink;
        @FXML public  Button afficheListe;

        @FXML private Button goToMenu;
        @FXML private Button importFile;
        @FXML private Button guestCan;
        @FXML private Button hostCan;
        
        public static ObservableList<AdolescentPlus> guests=FXCollections.observableArrayList();
        public static ObservableList<AdolescentPlus> hosts=FXCollections.observableArrayList();

        public static String guestImportPath="";
        public static String hostImportPath="";

        public static AdolescentPlus selectedGuest;
        public static AdolescentPlus selectedHost;

        private ListeController listeController=SceneManager.getController("Liste");


        public void initialize() {
                System.out.println("Initialisation...");
                ImportExport ie=new ImportExport();
            //    String importPath=System.getProperty("user.dir")+File.separator+"demo"+File.separator+"src"+File.separator+"main"+File.separator+"java"+File.separator+"test"+File.separator+"guests.csv";
               // PairingController.guestImportPath = System.getProperty("user.dir") + File.separator + "res" + File.separator + "imports" + File.separator + "guests.csv";
                PairingController.guestImportPath="guests.csv"; 
                PairingController.hostImportPath="hosts.csv";
                //System.out.println(System.getProperty("user.dir") + File.separator + "res" + File.separator + "imports" + File.separator + "guests.csv");
                //System.out.println("/home/infoetu/ulysse.petillon.etu/B2/res/imports/guests.csv");
                guests.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(guestImportPath)));
                // System.out.println(ie.importAdolescents(guestImportPath));
                hosts.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(hostImportPath)));
                System.out.println(hosts);
                // String guestStr = "";
                // String hostStr = "";

                // for (AdolescentPlus a: guests) {
                //         guestStr += a.toString() + "\n";
                // }

                // for (AdolescentPlus a: hosts) {
                //         hostStr += a.toString() + "\n";
                // }
                infoGuest.setText("");
                infoHost.setText("");

                listeGuest.setItems(guests);
                listeHost.setItems(hosts);
                
                // listeHost.getItems().addAll(FXCollections.observableArrayList(hosts));  

                listeGuest.getSelectionModel().getSelectedItems().addListener(new ChangeListAdoGuest());
                listeHost.getSelectionModel().getSelectedItems().addListener(new ChangeListAdoHost());
                

                System.out.println(this.listeController);
        }
   
        class ChangeListAdoGuest implements ListChangeListener<AdolescentPlus> {
                public void onChanged(Change<? extends AdolescentPlus> report) {
                        AdolescentPlus selected=listeGuest.getSelectionModel().getSelectedItem();
                        infoGuest.setText(selected.toStringLong());
                        selectedGuest=selected;
                        System.out.println(selectedGuest.toStringName());
                        listeController.setLabelSelecText(selectedGuest.toStringName());
                }
        }
        class ChangeListAdoHost implements ListChangeListener<AdolescentPlus>{
                public void onChanged(Change<? extends AdolescentPlus> report){
                        AdolescentPlus selected=listeHost.getSelectionModel().getSelectedItem();
                        infoHost.setText(selected.toStringLong());
                        selectedHost=selected;
                }
        }


        //Force et interdits
        public void addForce(ActionEvent event){
                if((selectedGuest.getPresetPaired()==null)&&(selectedHost.getPresetPaired()==null)){
                        selectedGuest.setPresetPaired(selectedHost);
                        selectedHost.setPresetPaired(selectedGuest);
                }
        }
        public void addForbidden(ActionEvent event){
                selectedGuest.addForbidden(selectedHost);
                selectedHost.addForbidden(selectedGuest);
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
                SceneManager.createPopUp("Import");
                SceneManager.showPopUp();
                // SceneManager.switchPopup("Import");        
                }

        //
        public void switchToCalc(ActionEvent event){
                SceneManager.switchScene("Calcul");
        }
        
        public void switchToMenu(ActionEvent event){
                SceneManager.switchScene("Accueil");
        }

        public void afficherListe(ActionEvent event){
                // try{
                //         FXMLLoader loader=new FXMLLoader(getClass().getResource("../../fxml/liste.fxml"));
                //         Parent root=loader.load();

                //         Stage stage=new Stage();
                //         stage.setTitle("Infos");
                //         Scene scene=new Scene(root);
                //         stage.initModality(Modality.NONE);
                //         stage.setResizable(true);
                //         stage.setScene(scene);
                //         stage.show();

                // }catch(Exception e){
                //         e.printStackTrace();
                //         System.out.println(e.getMessage());
                //         System.out.println("Impossible de trouver le fichier XML");
                // }
                Stage stage=new Stage();
                stage.setTitle(guestImportPath);
                stage.setTitle("Restrictions");
                Scene scene = SceneManager.getScene("Liste");
                stage.initModality(Modality.NONE);
                stage.setResizable(true);
                stage.setScene(scene);
                stage.show();               
        }
}
