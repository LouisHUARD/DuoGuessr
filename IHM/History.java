import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.Pair;

public class History extends Application {
private Stage primaryStageRef;
Boolean aDroite = false; 

    // Attributs et constructeurs du voyage
    public static class Voyage {
        public String fileName;
        public int tailleFichier;

        public Voyage(String fileName, int tailleFichier) {
            this.fileName = fileName;
            this.tailleFichier = tailleFichier;
        }
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStageRef = primaryStage;
        
        // Titre
        Label titleLabel = new Label("HISTORY");
        titleLabel.setStyle("-fx-text-fill: #FFF3B0; -fx-font-weight: bolder; -fx-font-size: 24px;");

        // Bouton vers menu
        Image homeImage = new Image("https://img.icons8.com/m_sharp/512/FFFFFF/home.png"); //TODO mettre en local
        ImageView homeView = new ImageView(homeImage);
        homeView.setFitWidth(20);
        homeView.setFitHeight(20);
        Button homeButton = new Button();
        homeButton.setGraphic(homeView);
        homeButton.setStyle("-fx-background-color:lightblue;");

        // Menu à droite
        Region topBarSpacer = new Region();
        HBox.setHgrow(topBarSpacer, Priority.ALWAYS);

        // Barre titre + Menu
        HBox topBar = new HBox(titleLabel, topBarSpacer, homeButton);

        // ListView voyage
        ListView<Voyage> listView = new ListView<>();
        VBox listContainer = new VBox(listView); 
        listContainer.setPadding(new Insets(0, 50, 50, 20)); // placement
       

        // Voyages exemples
        listView.getItems().addAll(
            new Voyage("FRANCE - ALLEMAGNE - 2017", 20),
            new Voyage("ESPAGNE - ITALIE 2017", 10),
            new Voyage("ITALIE - ALLEMAGNE 2014", 90),
            new Voyage("FRANCE - ALLEMAGNE - 2017", 20),
            new Voyage("ESPAGNE - ITALIE 2017", 10),
            new Voyage("ITALIE - ALLEMAGNE 2014", 90),
            new Voyage("FRANCE - ALLEMAGNE - 2017", 20),
            new Voyage("ESPAGNE - ITALIE 2017", 10),
            new Voyage("ITALIE - ALLEMAGNE 2014", 90)
        );
        

        // Cell factory, un enfer
        listView.setCellFactory(new Callback<>() {
            @Override
            public ListCell<Voyage> call(ListView<Voyage> lv) {
                return new VoyageCell();
            }
        });
        
        //double clic ouvrir apercu
        listView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // pas trouvé + pratique
                Voyage selected = listView.getSelectionModel().getSelectedItem();
                if (selected != null) { //par sécurité, pas nécessaire à mon avis
                    voirPreview(selected);
                }
            }
        });

        //suppression par touche suppr
        listView.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case DELETE:
                    Voyage selected = listView.getSelectionModel().getSelectedItem();   
                    if (selected != null) {
                        listView.getItems().remove(selected);
                    }
                    break;
                default:
                    break;
                }
        });

        
        VBox root = new VBox(topBar, listContainer);
        root.setStyle("-fx-background-color: linear-gradient(to top, #3E6887, #3E6887, #5698C8);");

       
        Scene scene = new Scene(root, 600, 400);
        listView.maxWidthProperty().bind(scene.widthProperty().multiply(0.90));

        primaryStage.setTitle("History");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Attributs Cells de la ListView
    private static class VoyageCell extends ListCell<Voyage> {
        private final HBox content;
        private final Text fileNameText;
        private final Text fileSizeText;
        private final Button deleteButton;
        private final ImageView trashIcon;
        private final Region spacer;

        // Icone suppr (statique pour éviter de recharger l'image)
        private static final Image TRASH_IMAGE = new Image("https://cdn-icons-png.flaticon.com/512/561/561125.png"); //TODO mettre en local

        public VoyageCell() {
            fileNameText = new Text();
            fileNameText.setStyle("-fx-text-overrun: ellipsis;"); // Si nom fichier trop long, coupé par "..."
            fileSizeText = new Text();

            // Bouton suppr
            trashIcon = new ImageView(TRASH_IMAGE);
            deleteButton = new Button();
            deleteButton.setStyle("-fx-background-color: transparent;");
            deleteButton.setGraphic(trashIcon);

            // Espace entre elements et bouton suppr
            spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS); 

            // Arrangement des éléments dans cells 
            HBox infoBox = new HBox(fileNameText, fileSizeText, spacer, deleteButton);
            infoBox.setSpacing(40);

            content = new HBox(infoBox);
            content.setMaxWidth(10);
            content.setSpacing(10);

            //suppression par clic icone    
            deleteButton.setOnAction(e -> {
                Voyage item = getItem(); 
                 if (item != null) { // je pense pas nécessaire mais garde par sécurité
                getListView().getItems().remove(item); 
                //TODO rajouter appel supprimer sauvegarde
            }
            });
            

        }


        @Override
        protected void updateItem(Voyage voyage, boolean empty) {
            super.updateItem(voyage, empty);
            if (empty || voyage == null) {
            setGraphic(null);
            } else {
            fileNameText.setText(voyage.fileName);
            fileSizeText.setText(voyage.tailleFichier + " Ko");

            if (isSelected()) { //Cellule selectionnée, texte + gros et blanc
                fileNameText.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-fill: white;"); 
                fileSizeText.setStyle("-fx-fill: white;");
                trashIcon.setFitWidth(35);
                trashIcon.setFitHeight(35);
            } else { //sinon les cellules gardent le style meme deselect
                fileNameText.setStyle("-fx-font-weight: normal; -fx-font-size: 14px; -fx-fill: black;");
                fileSizeText.setStyle("-fx-font-size: 12px; -fx-fill: black;");
                trashIcon.setFitWidth(30);
                trashIcon.setFitHeight(30);
            }

            setGraphic(content);
            }
        }
    }

    //fenetre de preview
    private void voirPreview(Voyage voyage) {
       
        Stage apercu = new Stage();
        apercu.setTitle(voyage.fileName);

        VBox fond = new VBox(); 
        fond.setStyle("-fx-background-color: linear-gradient(to top, #3E6887, #3E6887, #5698C8);");
        
        Label titre = new Label(voyage.fileName);
        Label infos = new Label("Taille fichier : " + voyage.tailleFichier + " Ko");
        fond.getChildren().addAll(titre, infos);
        titre.setStyle("-fx-text-fill: #FFF3B0; -fx-font-weight: bolder; -fx-font-size: 24px;");
        infos.setStyle("-fx-text-fill:rgb(255, 255, 255); -fx-font-size: 18px;");

        //TODO rajouter values de hashmap

        Scene scene = new Scene(new VBox(fond), 400, 600);
        apercu.setScene(scene);

         if (aDroite) {
            apercu.setX(primaryStageRef.getX() + primaryStageRef.getWidth() + 10);
        } else {
            apercu.setX(primaryStageRef.getX() - 400 - 10);
        }
        apercu.setY(primaryStageRef.getY());
        aDroite = !aDroite;
        apercu.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}