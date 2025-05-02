package twisk.vues;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.TailleComposants;

public class VueActiviteIG extends VueEtapeIG {
    private HBox zoneClients ;
    public VueActiviteIG(MondeIG monde, EtapeIG etape) {
        super(monde, etape);
        zoneClients = new HBox();
        this.setPrefSize(etape.getLargeur(), etape.getHauteur());

        // Définir la taille préférée de la zoneClients
        int largPrefzoneClient = TailleComposants.getInstance().getLargeurPrefZoneClient();
        int hautPrefZoneClient = TailleComposants.getInstance().getHauteurPrefZoneClient() ;
        zoneClients.setPrefSize(largPrefzoneClient, hautPrefZoneClient);

        zoneClients.getStyleClass().add("zoneClients-"+monde.getStyle());
        if(monde.estEtapeSelectionnee(etape)){
            this.getStyleClass().add("activite-Selectionnee-"+monde.getStyle());
        }else{
            this.getStyleClass().add("activite-"+monde.getStyle());
        }

        this.setAlignment(Pos.CENTER);

        this.getChildren().addAll(hBoxText, zoneClients);

    }

}
