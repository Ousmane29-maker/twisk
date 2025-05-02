package twisk.vues;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Polyline;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.TailleComposants;

public abstract class VueArcIG extends Pane {
    protected MondeIG monde ;
    protected ArcIG arc;
    protected Polyline triangle;
    protected int xD, yD, xF, yF;

    public VueArcIG(MondeIG monde, ArcIG arc) {
        this.monde = monde ;
        this.arc = arc;
        this.xD = arc.getPdc1().getPosCentreX();
        this.yD = arc.getPdc1().getPosCentreY();
        this.xF = arc.getPdc2().getPosCentreX();
        this.yF = arc.getPdc2().getPosCentreY();

        this.setOnMouseClicked(new EcouteurArc(monde, arc));
        this.setPickOnBounds(false); //La détection des clics n'est activée que sur la partie visible du Pane.

    }

    protected void createArrow(double xF, double yF, double angle) {
        double taille = TailleComposants.getInstance().getLongueurCoteTriangle();
        double h = taille * Math.sqrt(3) / 2;

        double x1 = xF - h * Math.cos(angle);
        double y1 = yF - h * Math.sin(angle);
        double x2 = x1 + (taille / 2) * Math.sin(angle);
        double y2 = y1 - (taille / 2) * Math.cos(angle);
        double x3 = x1 - (taille / 2) * Math.sin(angle);
        double y3 = y1 + (taille / 2) * Math.cos(angle);

        triangle = new Polyline(xF, yF,
                x2, y2,
                x3, y3,
                xF, yF);

        if (monde.estArcSelectionne(arc)){
            triangle.getStyleClass().add("triangle-Selectionne-"+monde.getStyle());
        }else{
            triangle.getStyleClass().add("triangle-"+monde.getStyle());
        }

    }
}
