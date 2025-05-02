package twisk.vues;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;

import java.awt.event.ActionEvent;

public class EcouteurEtape implements EventHandler<MouseEvent> {
    private MondeIG monde;
    private EtapeIG etape ;
    public EcouteurEtape(MondeIG monde, EtapeIG etape){
        this.monde = monde;
        this.etape = etape;
    }
    @Override
    public void handle(MouseEvent mouseEvent) {
        if(monde.estEtapeSelectionnee(etape)){
            monde.deselectionnerEtape(etape);
        }else{
            monde.selectionnerEtape(etape);
        }
    }
}
