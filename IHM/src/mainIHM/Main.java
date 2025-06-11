package mainIHM;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override


    

    public void start(Stage primaryStage) {
        SceneManager.setPrimaryStage(primaryStage);
    
        // sm.loadScene("");
        SceneManager.loadScene("Accueil");
        SceneManager.loadScene("Pairing");
        SceneManager.loadScene("Import");
        SceneManager.loadScene("Calcul");

        SceneManager.createPopUp("Import");


        SceneManager.switchScene("Accueil");
    }
    public static void main(String[] args) {
        launch(args);
    }
}
