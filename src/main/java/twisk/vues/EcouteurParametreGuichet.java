package twisk.vues;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import twisk.mondeIG.MondeIG;

public class EcouteurParametreGuichet implements EventHandler<ActionEvent> {

    private MondeIG monde;
    public EcouteurParametreGuichet(MondeIG monde) {
        this.monde = monde ;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Stage parametreStage = new Stage();
        parametreStage.setTitle("Paramètre du guichet");
        parametreStage.initModality(Modality.APPLICATION_MODAL);
        Label labelNbJetons = new Label("Nombre de jetons :");
        Spinner spinnerNbJetons = new Spinner<>(0,100,3);
        spinnerNbJetons.setEditable(false);
        HBox hBoxNbJetons = new HBox(10);
        hBoxNbJetons.getChildren().addAll(labelNbJetons, spinnerNbJetons);
        hBoxNbJetons.setAlignment(Pos.CENTER);

        Button annuler = new Button("Annuler");
        annuler.getStyleClass().add("bouton-annuler") ;
        Button valider = new Button("Valider");
        valider.getStyleClass().add("bouton-valider") ;
        HBox hBoxButtons = new HBox(30);
        hBoxButtons.getChildren().addAll(annuler, valider) ;
        hBoxButtons.setAlignment(Pos.CENTER);

        // Fermer la fenêtre de paramètres avec annuler.
        annuler.setOnAction(e-> {
            monde.effacerEtapeSelectionnee();
            monde.notifierObservateurs();
            parametreStage.close() ;
        });

        valider.setOnAction(e -> {
            int nbJetons = (int) spinnerNbJetons.getValue();
            monde.setParametreGuichet(nbJetons);
            parametreStage.close(); // Fermer la fenêtre

        });


        VBox root = new VBox(30);
        root.getStyleClass().add("root-param") ;
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(hBoxNbJetons, hBoxButtons);
        Scene scene = new Scene(root, 350,150);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        parametreStage.setScene(scene);
        parametreStage.show();

    }
}
