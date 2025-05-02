package twisk.vues;

import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import twisk.mondeIG.MondeIG;


public class VueOutils extends TilePane implements Observateur{
    private Button btnAjouterActivite ;
    private Button btnAjouterGuichet ;
    private MondeIG monde ;
    public VueOutils(MondeIG monde){
        this.monde = monde ;
        this.btnAjouterActivite = new Button();
        this.btnAjouterGuichet = new Button();

        Image imageAjouterActivite = new Image(getClass().getResourceAsStream("/images/ajouterActivite.png"), 40, 40, true, true) ;
        ImageView iconAjouterActivite = new ImageView(imageAjouterActivite) ;

        Image imageAjouterGuichet = new Image(getClass().getResourceAsStream("/images/ajouterGuichet.png"), 40, 40, true, true) ;
        ImageView iconAjouterGuichet = new ImageView(imageAjouterGuichet) ;

        this.btnAjouterActivite.setGraphic(iconAjouterActivite);
        this.btnAjouterGuichet.setGraphic(iconAjouterGuichet);

        Tooltip tooltipActivite = new Tooltip("Ajouter une activité") ;
        this.btnAjouterActivite.setTooltip(tooltipActivite);
        Tooltip tooltipGuichet = new Tooltip("Ajouter un guichet") ;
        this.btnAjouterGuichet.setTooltip(tooltipGuichet);

        this.btnAjouterActivite.setOnAction(new EcouteurBouton(monde, "Activité"));
        this.btnAjouterGuichet.setOnAction(new EcouteurBouton(monde, "Guichet"));

        this.getChildren().addAll(btnAjouterActivite, btnAjouterGuichet);
        this.setHgap(10);
        this.monde.ajouterObservateur(this);
    }
    @Override
    public void reagir() {

    }
}
