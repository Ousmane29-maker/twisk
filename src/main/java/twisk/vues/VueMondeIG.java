package twisk.vues;

import javafx.scene.input.DataFormat;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Pane;
import twisk.mondeIG.*;

import java.util.Iterator;

public class VueMondeIG extends Pane implements Observateur {

    private MondeIG monde;
    public VueMondeIG(MondeIG monde){
        this.monde = monde ;
        reagir();
        this.setOnMouseClicked(new EcouteurPointDeControle(monde));

        this.setOnDragOver(dragEvent -> {
            Dragboard dragboard = dragEvent.getDragboard();
            if(dragboard.hasString() && dragboard.getString().contains("etape")){
                dragEvent.acceptTransferModes(TransferMode.MOVE);
            }
            dragEvent.consume();
        });

        this.setOnDragDropped(dragEvent -> {
            Dragboard dragboard = dragEvent.getDragboard();
            monde.relocateEtape(dragboard.getString(), dragEvent.getX(), dragEvent.getY()) ;
            dragEvent.setDropCompleted(true);
            dragEvent.consume();
        });

        this.monde.ajouterObservateur(this);
    }
    @Override
    public void reagir() {
        this.getChildren().clear(); // suppression des anciens composants, avant de le refaire
        //ajouts des arcs
        Iterator<ArcIG> iterator = monde.iteratorArc();
        while(iterator.hasNext()){
            ArcIG arcIG = iterator.next();
            VueArcIG vueArc;
            if(arcIG.estUneCourbe()){
                vueArc = new VueCourbeIG(monde, (CourbeIG) arcIG);
            }else{
                vueArc = new VueLigneDroiteIG(monde, (LigneDroiteIG) arcIG);
            }
            this.getChildren().add(vueArc);
        }

        //ajouts des etapes et points de controles
        for(EtapeIG etape : monde){
            // ajout de l'etape en premier
            if(etape.estActivite()){
                VueActiviteIG vueActiviteIG = new VueActiviteIG(monde, etape);
                vueActiviteIG.relocate(etape.getPosX(), etape.getPosY());
                this.getChildren().add(vueActiviteIG);
            }else{
                // Guichet...
                VueGuichetIG vueGuichetIG = new VueGuichetIG(monde, etape);
                vueGuichetIG.relocate(etape.getPosX(), etape.getPosY());
                this.getChildren().add(vueGuichetIG);
            }

            for(PointDeControleIG pdc : etape){
                VuePointDeControleIG vuePdc = new VuePointDeControleIG(monde, pdc);
                this.getChildren().add(vuePdc);
            }
        }
    }
}
