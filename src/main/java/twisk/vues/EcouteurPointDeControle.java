package twisk.vues;


import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.PointDeControleIG;

import java.util.ArrayList;

public class EcouteurPointDeControle implements EventHandler<MouseEvent> {
    private MondeIG monde;
    private ArrayList<PointDeControleIG> pointDeControles;

    public EcouteurPointDeControle(MondeIG monde) {
        this.monde = monde;
        pointDeControles = new ArrayList<>(2);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        double x = mouseEvent.getX();
        double y = mouseEvent.getY();
        PointDeControleIG pdc = monde.getPointDeControleClique(x, y);

        // Si c'est le premier clic et qu'il n'est pas un PDC, on ne fait rien
        if (pointDeControles.isEmpty() && pdc == null) {
            return; //Quitter bye !
        }
        // Si c'est un PointDeControleIG, on continue l'enregistrement
        if (pdc != null) {
            pointDeControles.add(pdc);
        }
        // Enregistrer aussi les points cliqués
        monde.ajouterPointsCliques(x, y);

        // Si on a bien deux points de contrôle sélectionnés, on crée l'arc
        if (pointDeControles.size() == 2) {
            try {
                if (monde.sizePointsCliques() == 4) {
                    monde.ajouter(pointDeControles.get(0), pointDeControles.get(1));
                }
                if (monde.sizePointsCliques() == 8) {
                    monde.ajouter(pointDeControles.get(0), pointDeControles.get(1),
                            monde.getPointCliques(2), monde.getPointCliques(3),
                            monde.getPointCliques(4), monde.getPointCliques(5));
                }
            } catch (TwiskException e) {
                String header = "Erreur lors de la création de l'arc" ;
                AlerteOutils.afficherAlerte(header, e.getMessage());
            } finally {
                pointDeControles.clear();
                monde.effacerPointsCliques();
            }
        }
    }



}
