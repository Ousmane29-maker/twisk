package twisk.vues;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.SimulationIG;


public class VueOutils extends TilePane implements Observateur{
    private Button btnAjouterActivite ;
    private Button btnAjouterGuichet ;

    private Button btnStart;

    private Button btnSimuler ;
    private MondeIG monde ;

    public VueOutils(MondeIG monde){
        this.monde = monde ;
        this.btnAjouterActivite = new Button();
        this.btnAjouterGuichet = new Button();
        this.btnSimuler = new Button() ;
//        this.btnStart = new Button();
//        updateStartButton();

        Image imageAjouterActivite = new Image(getClass().getResourceAsStream("/images/ajouterActivite.png"), 40, 40, true, true) ;
        ImageView iconAjouterActivite = new ImageView(imageAjouterActivite) ;

        Image imageAjouterGuichet = new Image(getClass().getResourceAsStream("/images/ajouterGuichet.png"), 40, 40, true, true) ;
        ImageView iconAjouterGuichet = new ImageView(imageAjouterGuichet) ;

        Image imageSimuler = new Image(getClass().getResourceAsStream("/images/run.png"), 40, 40, true, true) ;
        ImageView iconSimuler = new ImageView(imageSimuler) ;

        this.btnAjouterActivite.setGraphic(iconAjouterActivite);
        this.btnAjouterGuichet.setGraphic(iconAjouterGuichet);
        this.btnSimuler.setGraphic(iconSimuler);

        Tooltip tooltipActivite = new Tooltip("Ajouter une activité") ;
        this.btnAjouterActivite.setTooltip(tooltipActivite);
        Tooltip tooltipGuichet = new Tooltip("Ajouter un guichet") ;
        this.btnAjouterGuichet.setTooltip(tooltipGuichet);
        Tooltip tooltipSimuler= new Tooltip("Lancer la simulation") ;
        this.btnSimuler.setTooltip(tooltipSimuler);

        this.btnAjouterActivite.setOnAction(new EcouteurBouton(monde, "Activité"));
        this.btnAjouterGuichet.setOnAction(new EcouteurBouton(monde, "Guichet"));
        this.btnSimuler.setOnAction(new EcouteurSimuler(monde)) ;

        this.getChildren().addAll(btnAjouterActivite, btnAjouterGuichet, btnSimuler);
        this.setHgap(10);
        this.monde.ajouterObservateur(this);
    }

    /**
     * Change l'apparence du bouton start dès que la simulation est lancé
     */
//    private void updateStartButton() {
//        Runnable commande = new Runnable() {
//            @Override
//            public void run() {
//                if(!monde.isRunning()) {
//                    Image imageStart = new Image(getClass().getResourceAsStream("/images/buttonStart.png"), 40, 40, true, true);
//                    ImageView iconStart = new ImageView(imageStart) ;
//                    btnStart.setGraphic(iconStart);
//                    Tooltip tooltipStart = new Tooltip("Commence une processus ") ;
//                    btnStart.setTooltip(tooltipStart);
//                    btnStart.setOnAction(new EcouteurStartBouton(monde));
//
//
//                } else {
//                    Image imageStop = new Image(getClass().getResourceAsStream("/images/buttonStart.png"), 40, 40, true, true);
//                    ImageView iconStop = new ImageView(imageStop) ;
//                    btnStart.setGraphic(iconStop);
//                    Tooltip tooltipStart = new Tooltip("arrete une processus ") ;
//                    btnStart.setTooltip(tooltipStart);
//                    btnStart.setOnAction(new EcouteurStartBouton(monde));
//
//                }
//            }
//        };
//        if(Platform.isFxApplicationThread()){
//            commande.run();
//        }else {
//            Platform.runLater(commande);
//        }
//    }
    @Override
    public void reagir() {

    }
}
