package twisk.vues;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import twisk.mondeIG.ClientIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.TailleComposants;

import java.util.Iterator;

public class VueActiviteIG extends VueEtapeIG {
    private HBox zoneClients ;
    public VueActiviteIG(MondeIG monde, EtapeIG etape) {
        super(monde, etape);

        zoneClients = new HBox(5);  // Espacement entre clients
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

        // Ajout des clients dans la zoneClients
        Iterator<ClientIG> it = etape.iteratorClient();
        while (it.hasNext()) {
            ClientIG client = it.next();
            VueClientIG vueClient = new VueClientIG(client);
            zoneClients.getChildren().add(vueClient);
        }

        this.setAlignment(Pos.CENTER);

        this.getChildren().addAll(hBoxText, zoneClients);

    }

}
