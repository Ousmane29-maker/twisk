package twisk.vues;

import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.*;

import javax.swing.text.html.ImageView;

public class VuePointDeControleIG extends Circle implements Observateur{
    private MondeIG monde ;
    private PointDeControleIG pdc;

    public VuePointDeControleIG(MondeIG monde, PointDeControleIG pdc){
        this.relocate(pdc.getPosCentreX(), pdc.getPosCentreY());
        this.setRadius(TailleComposants.getInstance().getRayonPointDeControle());
        this.getStyleClass().add("pointDeControle-"+monde.getStyle()) ;

        this.setOnDragDetected(mouseEvent ->  {
            Dragboard dragboard = this.startDragAndDrop(TransferMode.MOVE);

            SnapshotParameters parameters = new SnapshotParameters() ;
            parameters.setFill(Color.TRANSPARENT);
            WritableImage snapshot = this.snapshot(parameters, null) ;
            dragboard.setDragView(snapshot);

            ClipboardContent content = new ClipboardContent();
            content.putString(pdc.getId()) ;
            dragboard.setContent(content) ;
            monde.setPdcDepart(pdc);
            mouseEvent.consume();
        });

        this.setOnDragOver( dragEvent -> {
            Dragboard dragboard = dragEvent.getDragboard();
            if(dragboard.hasString() && dragboard.getString().contains("PDC")){
                dragEvent.acceptTransferModes(TransferMode.MOVE);
            }
            dragEvent.consume();
        });

        this.setOnDragDropped(dragEvent -> {
            // Créer un arc entre le point de départ (pdc) et le point final
            try {
                monde.ajouter(monde.getPdcDepart(), pdc);
            } catch (TwiskException e) {
                String header = "Erreur lors de la création de l'arc" ;
                AlerteOutils.afficherAlerte(header, e.getMessage());
            }
            // Indiquer que l'opération de drag et drop est terminée
            dragEvent.setDropCompleted(true);
            // Consommer l'événement pour éviter que d'autres gestionnaires ne l'interceptent
            dragEvent.consume();
        });


    }

    @Override
    public void reagir() {
        this.relocate(pdc.getPosCentreX(), pdc.getPosCentreY());
    }
}
