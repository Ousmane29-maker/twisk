package twisk.vues;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Arc;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;

public class EcouteurArc implements EventHandler<MouseEvent> {
    private MondeIG monde;
    private ArcIG arc ;
    public EcouteurArc(MondeIG monde, ArcIG arc){
        this.monde = monde;
        this.arc = arc ;
    }
    @Override
    public void handle(MouseEvent mouseEvent) {
        if(monde.estArcSelectionne(arc)){
            monde.deselectionnerArc(arc);
        }else{
            monde.selectionnerArc(arc);
        }
    }
}