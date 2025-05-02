package twisk.vues;

import javafx.scene.shape.Line;

import twisk.mondeIG.LigneDroiteIG;
import twisk.mondeIG.MondeIG;

public class VueLigneDroiteIG extends VueArcIG {

    public VueLigneDroiteIG(MondeIG monde, LigneDroiteIG ligneDroiteIG) {
        super(monde, ligneDroiteIG);

        // Création de la ligne
        Line line = new Line(xD, yD, xF, yF);
        if(monde.estArcSelectionne(arc)){
            line.getStyleClass().add("ligne-Selectionnee-"+monde.getStyle());
        }else{
            line.getStyleClass().add("ligne-"+monde.getStyle());
        }


        // Calcul de l'angle de la flèche
        double angle = Math.atan2(yF - yD, xF - xD);
        createArrow(xF, yF, angle);

        this.getChildren().addAll(line, triangle);


    }
}
