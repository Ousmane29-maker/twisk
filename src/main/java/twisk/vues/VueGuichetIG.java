package twisk.vues;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import twisk.mondeIG.*;

import java.util.ArrayList;
import java.util.Iterator;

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
            hBox.setAlignment(Pos.CENTER); // centrer le client
            cases.add(hBox);
        }

        setSensCirculation();

        Iterator<ClientIG> it = etape.iteratorClient();
        while(it.hasNext()){
            ClientIG client = it.next() ;
            VueClientIG vueClient = new VueClientIG(client);
            int rang = client.getRangClient();
            if (rang >= 0 && rang < cases.size()) {
                if (etape.getSensCirculation()) {
                    cases.get(cases.size() - rang - 1).getChildren().add(vueClient);

                } else {
                    cases.get(rang).getChildren().add(vueClient);

                }
            }

        }

        zoneClientsGuichet.getChildren().addAll(cases);
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(hBoxText, zoneClientsGuichet);
    }

    private void setSensCirculation() {
        for (ArcIG arc : monde.getArcs()) {
            if (arc.getPdc2().getEtape() == etape) {
                if (arc.getPdc2() == etape.getPdcGauche()) {
                    etape.setSensCirculation(true);  // entree a gauche
                } else if (arc.getPdc2() == etape.getPdcDroite()) {
                    etape.setSensCirculation(false); // entree a droit
                }
            }
        }
    }



}
