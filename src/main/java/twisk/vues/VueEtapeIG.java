package twisk.vues;

import javafx.geometry.Pos;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;



public abstract class VueEtapeIG extends VBox{
    protected MondeIG monde ;
    protected EtapeIG etape;

    protected Label label;
    protected HBox hBoxText;

    public VueEtapeIG(MondeIG monde, EtapeIG etape) {
        this.monde = monde;
        this.etape = etape;
        label = new Label();
        label.setText(etape.toString());
        hBoxText = new HBox(2) ;
        hBoxText.setAlignment(Pos.CENTER);
        if(etape.estEntree()){
            Image image = new Image(getClass().getResourceAsStream("/images/entree.png"), 20, 20, true, true) ;
            ImageView iconEntree = new ImageView(image) ;
            hBoxText.getChildren().add(iconEntree);
        }
        if(etape.estSortie()){
            Image image = new Image(getClass().getResourceAsStream("/images/sortie.png"), 20, 20, true, true) ;
            ImageView iconSortie = new ImageView(image) ;
            hBoxText.getChildren().add(iconSortie);
        }

        hBoxText.getChildren().add(label) ;

        this.setOnMouseClicked(new EcouteurEtape(monde, etape));

        this.setOnDragDetected(mouseEvent -> {
            Dragboard db = this.startDragAndDrop(TransferMode.MOVE);
            SnapshotParameters parameters = new SnapshotParameters() ;
            parameters.setFill(Color.TRANSPARENT);
            WritableImage snapshot = this.snapshot(parameters, null) ;
            db.setDragView(snapshot);
            ClipboardContent content = new ClipboardContent();
            content.putString(etape.getIdentifiant());
            db.setContent(content);
            mouseEvent.consume(); // Empêche la propagation après le traitement
        });
        this.setId(etape.getIdentifiant()); // On attache l'id au composant graphique.
    }

}
