package twisk.vues;

import javafx.scene.shape.CubicCurve;
import twisk.mondeIG.CourbeIG;
import twisk.mondeIG.MondeIG;

public class VueCourbeIG extends VueArcIG {

    public VueCourbeIG(MondeIG monde, CourbeIG courbe) {
        super(monde, courbe);

        // Création de la courbe
        CubicCurve cubic = new CubicCurve();
        cubic.setStartX(xD);
        cubic.setStartY(yD);
        cubic.setControlX1(courbe.getControleX1());
        cubic.setControlY1(courbe.getControleY1());
        cubic.setControlX2(courbe.getControleX2());
        cubic.setControlY2(courbe.getControleY2());
        cubic.setEndX(xF);
        cubic.setEndY(yF);


        if (monde.estArcSelectionne(arc)) {
            cubic.getStyleClass().add("courbe-Selectionnee-"+monde.getStyle());
        }else {
            cubic.getStyleClass().add("courbe-"+monde.getStyle());
        }


        // Calcul de la tangente à la fin de la courbe
        double tangentX = 3 * (xF - cubic.getControlX2());
        double tangentY = 3 * (yF - cubic.getControlY2());
        double angle = Math.atan2(tangentY, tangentX);

        // Création de la flèche correctement orientée
        createArrow(xF, yF, angle);

        this.getChildren().addAll(cubic, triangle);

    }
}

