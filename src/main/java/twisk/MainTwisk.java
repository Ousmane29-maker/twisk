package twisk;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.TailleComposants;
import twisk.vues.VueMenu;
import twisk.vues.VueMondeIG;
import twisk.vues.VueOutils;

public class MainTwisk extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Twisk"); // titre de la fenetre
        BorderPane root = new BorderPane();
        MondeIG monde = new MondeIG() ;
        root.setTop(new VueMenu(monde));
        root.setCenter(new VueMondeIG(monde));
        root.setBottom(new VueOutils(monde));

        int largFenetre = TailleComposants.getInstance().getLargeurFenetre() ;
        int hautFenetre = TailleComposants.getInstance().getHauteurFenetre() ;
        Scene scene = new Scene(root, largFenetre, hautFenetre);

        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm()); // Appliquer le fichier CSS à la scène

        primaryStage.setScene(scene);
        primaryStage.show();
    }

        public static void main(String[] args) {
            launch(args);
            // Lancer l'application
        }


}