package twisk.vues;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.TailleComposants;

import java.util.ArrayList;

public class VueGuichetIG extends VueEtapeIG{
    private HBox zoneClientsGuichet;
    private ArrayList<HBox> cases;
    public VueGuichetIG(MondeIG monde, EtapeIG etape) {
        super(monde, etape);
        this.setPrefSize(etape.getLargeur(), etape.getHauteur());

        zoneClientsGuichet = new HBox(TailleComposants.getInstance().getGapZoneClientGuichet());

        // Définir la taille préférée de la zoneClients
        int largPrefzoneClientGuichet = TailleComposants.getInstance().getLargeurPrefZoneClientGuichet();
        int hautPrefZoneClientGuichet = TailleComposants.getInstance().getHauteurPrefZoneClientGuichet() ;
        zoneClientsGuichet.setPrefSize(largPrefzoneClientGuichet, hautPrefZoneClientGuichet);
        zoneClientsGuichet.getStyleClass().add("zoneClients-guichet");
        if(monde.estEtapeSelectionnee(etape)){
            this.getStyleClass().addAll("guichet-selectionne", "theme-"+monde.getStyle());

        }else{
            this.getStyleClass().addAll("guichet", "theme-"+monde.getStyle());
        }

        int nbCases = TailleComposants.getInstance().getNbCasesGuichet();
        cases = new ArrayList<>(nbCases);
        for(int i = 0; i < nbCases; i++){
            HBox hBox = new HBox();
            hBox.getStyleClass().add("caseClientsGuichet");
            // faire en sorte que les Hbox prennent tous la place disponible
            hBox.setPrefWidth(0);
            HBox.setHgrow(hBox, Priority.ALWAYS);
            cases.add(hBox);
        }

        zoneClientsGuichet.getChildren().addAll(cases);
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(hBoxText, zoneClientsGuichet);


    }
}
