package twisk.vues;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import twisk.exceptions.TempsException;
import twisk.mondeIG.MondeIG;

public class EcouteurParametreActivite implements EventHandler<ActionEvent> {
    private MondeIG monde;
    public EcouteurParametreActivite(MondeIG monde) {
        this.monde = monde ;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Stage parametreStage = new Stage();
        parametreStage.setTitle("Paramètres de l'Activité");
        parametreStage.initModality(Modality.APPLICATION_MODAL); //  a stage that blocks input events from being delivered to all windows from the same application, except for those from its child hierarchy.

        Label labelTemps = new Label("Temps (s) : 4 ") ;
        Slider sliderTemps = new Slider(0,100,4);

        sliderTemps.setPrefWidth(300);  // Largeur du slider
        sliderTemps.setPrefHeight(40);  // Hauteur du slider

        sliderTemps.setShowTickMarks(true);
        sliderTemps.setShowTickLabels(true);
        sliderTemps.setMajorTickUnit(10);
        sliderTemps.setBlockIncrement(1);

        // A chagque chagement de valeur du slider ...
        sliderTemps.valueProperty().addListener((obs, oldVal, newVal) -> {
            labelTemps.setText("Temps (s) : " + newVal.intValue());
        });

        HBox hBoxTemps = new HBox(10);
        hBoxTemps.getChildren().addAll(labelTemps, sliderTemps);
        hBoxTemps.setAlignment(Pos.CENTER);

        Label labelEcart = new Label("Écart de temps (s) :");
        Spinner spinnerEcart = new Spinner<>(0,100,2);
        spinnerEcart.setEditable(false); // empecher l'ecriture
        HBox hBoxEcart = new HBox(10);
        hBoxEcart.getChildren().addAll(labelEcart, spinnerEcart);
        hBoxEcart.setAlignment(Pos.CENTER);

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
            int temps = (int) sliderTemps.getValue();
            int ecart = (int) spinnerEcart.getValue();
            try {
                monde.setParametresActivite(temps, ecart);
                parametreStage.close(); // Fermer la fenêtre
            } catch (TempsException ex) {
                String header = "Valeur Invalide" ;
                AlerteOutils.afficherAlerte(header, ex.getMessage());

            }
        });


        VBox root = new VBox(30);
        root.getStyleClass().add("root-param") ;
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(hBoxTemps, hBoxEcart, hBoxButtons);
        Scene scene = new Scene(root, 450,250);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        parametreStage.setScene(scene);
        parametreStage.show();

    }
}
