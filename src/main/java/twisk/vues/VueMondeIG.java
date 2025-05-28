package twisk.vues;

import javafx.application.Platform;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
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
        Pane panneau = this ;
        Runnable command = new Runnable() {
            @Override
            public void run() {
                panneau.getChildren().clear(); // suppression des anciens composants, avant de le refaire
                //ajouts des arcs
                Iterator<ArcIG> iterator = monde.iteratorArc();
                while (iterator.hasNext()) {
                    ArcIG arcIG = iterator.next();
                    VueArcIG vueArc;
                    if (arcIG.estUneCourbe()) {
                        vueArc = new VueCourbeIG(monde, (CourbeIG) arcIG);
                    } else {
                        vueArc = new VueLigneDroiteIG(monde, (LigneDroiteIG) arcIG);
                    }
                    panneau.getChildren().add(vueArc);
                }

                //ajouts des etapes et points de controles
                for (EtapeIG etape : monde) {
                    // ajout de l'etape en premier
                    if (etape.estUneActivite()) {
                        VueActiviteIG vueActiviteIG = new VueActiviteIG(monde, etape);
                        vueActiviteIG.relocate(etape.getPosX(), etape.getPosY());
                        panneau.getChildren().add(vueActiviteIG);
                    } else {
                        // Guichet...
                        VueGuichetIG vueGuichetIG = new VueGuichetIG(monde, etape);
                        vueGuichetIG.relocate(etape.getPosX(), etape.getPosY());
                        panneau.getChildren().add(vueGuichetIG);
                    }

                    for (PointDeControleIG pdc : etape) {
                        VuePointDeControleIG vuePdc = new VuePointDeControleIG(monde, pdc);
                        panneau.getChildren().add(vuePdc);
                    }


                }

                //ajoute des clients
//                for (EtapeIG etape : monde) {
//                    int baseX = etape.getPosX() + 10;
//                    int baseY = etape.getPosY() + 50;
//
//                    int ecart = 20;
//
//                    int i = 0;
//                    for (ClientIG client : etape.getClientIGs()) {
//                        Circle cercle = new Circle(6);
//                        cercle.setFill(Color.DODGERBLUE);
//                        cercle.setStroke(Color.BLACK);
//                        cercle.setStrokeWidth(1);
//
//                        int x = baseX + i * ecart;
//                        int y = baseY;
//
//                        cercle.setCenterX(x);
//                        cercle.setCenterY(y);
//                        panneau.getChildren().add(cercle);
//
//                        System.out.println("🔵 Client " + client.getNoClient() + " à l'étape " + etape.getNom() + " position: (" + x + "," + y + ")");
//
//                        i++;
//                    }
//                }

                for (EtapeIG etape : monde) {
                    for (ClientIG client : etape.getClientIGs()) {
                        Circle c = new Circle(10);
                        c.setFill(Color.BLUE);
                        c.setStroke(Color.BLACK);

                        double x = etape.getPosX() + 20 + client.getRangClient() * 20;
                        double y = etape.getPosY() + etape.getHauteur() + 10;

                        c.setCenterX(x);
                        c.setCenterY(y);

                        panneau.getChildren().add(c);

//                        System.out.println(" Client " + client.getNoClient() + " à (" + x + "," + y + ")");
                    }
                }


            }
        };
        if(Platform.isFxApplicationThread()){
            command.run();
        }else{
            Platform.runLater(command);
        }
    }

}
