package twisk.exceptions;
import javafx.animation.PauseTransition;
import javafx.scene.control.Alert;
import javafx.util.Duration;

public class
TwiskException extends Exception {
    public TwiskException(String message){
        super((message));
    }

    /**
     * Message alerte en cas de création d'un arc sur la même étape.
     */
    public void alertMemeEtape(){
        Alert message = new Alert(Alert.AlertType.INFORMATION);
        message.setTitle("Impossible de créer l'arc");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Un arc ne peut pas être créé sur 2 points de la même étape");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas de cycle.
     */
    public void alertCycle(){
        Alert message = new Alert(Alert.AlertType.INFORMATION);
        message.setTitle("Impossible de créer l'arc");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Cet arc va créer un cycle");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas de chemin déjà existant
     */
    public void alertCheminDejaExistant(){
        Alert message = new Alert(Alert.AlertType.INFORMATION);
        message.setTitle("Impossible de créer l'arc");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Le chemin vers cette étape existe déjà");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas de création d'arc sur le même point.
     */
    public void alertMemePoint(){
        Alert message = new Alert(Alert.AlertType.INFORMATION);
        message.setTitle("Impossible de créer l'arc");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Un arc ne peut pas être créé sur le même point");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas d'écart-temps incorrect.
     */
    public void alertEcartTemps(){
        Alert message = new Alert(Alert.AlertType.INFORMATION);
        message.setTitle("Impossible de modifier l'écart-temps");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("L'écart-temps n'est pas valide");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas de délai incorrect.
     */
    public void alertTemps(){
        Alert message = new Alert(Alert.AlertType.INFORMATION);
        message.setTitle("Impossible de modifier le delai");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Le dalai n'est pas valide");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas de modification de l'écart-temps sans activité sélectionnée.
     */
    public void alertPlusieursSelection(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de modifier l'écart-temps");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Vous devez séléctionner 1 étape");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alerte en cas de nombre de jetons incorrect.
     */
    public void nbJErreur(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Nombre de jetons INCORRECT !");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Le nombre de jetons doit être compris entre 0 et 50");
        pause.play();
        message.showAndWait();
    }


}
