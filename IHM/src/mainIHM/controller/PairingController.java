package mainIHM.controller;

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
import main.Pair;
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

        private static ImportExport ie=new ImportExport();


        public void initialize() {
                System.out.println("Initialisation...");
                PairingController.guestImportPath="guests.csv"; 
                PairingController.hostImportPath="hosts.csv";
                guests.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(guestImportPath)));
                hosts.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(hostImportPath)));
                System.out.println(hosts);

                infoGuest.setText("");
                infoHost.setText("");

                listeGuest.setItems(guests);
                listeHost.setItems(hosts);
                
                listeGuest.getSelectionModel().getSelectedItems().addListener(new ChangeListAdoGuest());
                listeHost.getSelectionModel().getSelectedItems().addListener(new ChangeListAdoHost());
                
                System.out.println(this.listeController);
        }

        public static void reloadGuests(){
                guests.clear();
                guests.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(guestImportPath)));
        }

        public static void reloadHosts(){
                hosts.clear();
                hosts.addAll(AdolescentPlus.expandAdolescents(ie.importAdolescents(hostImportPath)));
        }
   
        class ChangeListAdoGuest implements ListChangeListener<AdolescentPlus> {
                public void onChanged(Change<? extends AdolescentPlus> report) {
                        AdolescentPlus selected=listeGuest.getSelectionModel().getSelectedItem();
                        infoGuest.setText(selected.toStringLong());
                        selectedGuest=selected;
                        System.out.println(selectedGuest.toStringName());
                        listeController.setLabelSelecText(selectedGuest.toStringName());
                        listeController.setListeEnnemies(selected);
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
                        ListeController.pairs.add(new Pair(selectedGuest, selectedHost));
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
