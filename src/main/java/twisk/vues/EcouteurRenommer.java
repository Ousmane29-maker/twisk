package twisk.vues;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextInputDialog;
import twisk.mondeIG.MondeIG;

public class EcouteurRenommer implements EventHandler<ActionEvent> {

    private MondeIG monde;

    public EcouteurRenommer(MondeIG monde){
        this.monde = monde;
    }
    @Override
    public void handle(ActionEvent actionEvent) {
        TextInputDialog dialog = new TextInputDialog() ;
        dialog.setTitle("Renommage");
        dialog.setHeaderText("Renommer les étapes sélectionnées");
        dialog.setContentText("Veuillez saisir le nom");

        // Définir le nom actuel, comme nom par defaut.
        dialog.getEditor().setText(monde.getNomEtapeSelectionne());

        dialog.showAndWait();
        String nomEtape = dialog.getResult();
        if(nomEtape != null){
            monde.renommer(nomEtape);
        }


    }
}
