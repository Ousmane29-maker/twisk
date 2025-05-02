package twisk.vues;

import javafx.animation.PauseTransition;
import javafx.scene.control.Alert;
import javafx.util.Duration;

public class AlerteOutils {
    public AlerteOutils(){

    }

    public static void afficherAlerte(String header, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING) ;
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.show();
        // Création d'une pause de 3 secondes.
        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        // Definition d'une action (fermer l'alerte apres la pause).
        pause.setOnFinished(event -> alert.close());
        // Démarrer la pause.
        pause.play();
        alert.getDialogPane().setStyle("-fx-background-color: #DAAB3A; -fx-font-size: 13px;");

    }
}
