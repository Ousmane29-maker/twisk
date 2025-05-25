package twisk.exceptions;
import javafx.animation.PauseTransition;
import javafx.scene.control.Alert;
import javafx.util.Duration;

public class MondeException extends Exception {

    public MondeException(String message){
        super((message));
    }

    public void alertSortie(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de lancer la simulation");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Il n'y a pas de sortie");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alèrte en cas de monde sans entré
     */
    public void alertEntree(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de lancer la simulation");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Il n'y a pas d'entrée");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alèrte si une étape n'est pas accessible.
     */
    public void alertEtapeNonAccessible(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de lancer la simulation");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Une étape n'est pas accessible");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alèrte si l'activité qui suit le guichet n'est pas une activité restreinte.
     */
    public void alertActiviteRestreinte(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de lancer la simulation");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Un guichet doit être suivie d'une activité restreinte");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alèrte si une étape qui n'est pas le sas de sortie n'a pas de successeurs.
     */
    public void alertEtapeSansSortie(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de lancer la simulation");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("Une étape est reliée à aucunes sorties du monde !");
        pause.play();
        message.showAndWait();
    }

    /**
     * Message alèrte si l'entré du monde est une activité restreinte.
     */
    public void alertEntreEstRestreinte(){
        Alert message = new Alert(Alert.AlertType.WARNING);
        message.setTitle("Impossible de lancer la simulation");
        message.setHeaderText(null);
        PauseTransition pause = new PauseTransition(Duration.millis(3000));
        pause.setOnFinished(event -> message.close());
        message.setContentText("L'entrée du monde est une activité restreinte !");
        pause.play();
        message.showAndWait();
    }
}
