package twisk.vues;

import javafx.application.Platform;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import twisk.mondeIG.MondeIG;

public class VueMenu extends MenuBar implements Observateur{

    private MondeIG monde ;
    private MenuItem renommer ;
    private MenuItem supprimer ;
    private MenuItem effacer ;

    private MenuItem entree ;
    private MenuItem sortie ;

    private MenuItem configurerActivite;
    private MenuItem configurerGuichet;
    public VueMenu(MondeIG monde){
        this.monde = monde;
        MenuItem quitter =  new MenuItem("Quitter") ;
        Menu fichier = new Menu("Fichier") ;
        fichier.getItems().add(quitter);

        supprimer =  new MenuItem("Supprimer la sélection") ;
        supprimer.setDisable(true); // par defaut
        renommer =  new MenuItem("Renommer la sélection") ;
        renommer.setDisable(true); // par defaut
        effacer = new MenuItem("Effacer la sélection") ;
        effacer.setDisable(true);
        Menu edition = new Menu("Édition") ;
        edition.getItems().addAll(supprimer, renommer, effacer);



        entree = new MenuItem("Entrée");
        entree.setDisable(true);
        sortie = new MenuItem("Sortie") ;
        sortie.setDisable(true);
        Menu menuMonde = new Menu("Monde") ;
        menuMonde.getItems().addAll(entree, sortie);

        configurerActivite = new MenuItem("Configurer l'activité");
        configurerActivite.setDisable(true);
        configurerGuichet = new MenuItem("Configurer le guichet");
        configurerGuichet.setDisable(true);
        Menu parametre = new Menu("Paramètres");
        parametre.getItems().addAll(configurerActivite, configurerGuichet) ;

        MenuItem styleParDefaut = new MenuItem("Style par défaut") ;
        MenuItem style1 = new MenuItem("Style 1");
        MenuItem style2 = new MenuItem("Style 2");
        MenuItem style3 = new MenuItem("Style 3");
        Menu style = new Menu("Style") ;
        style.getItems().addAll(styleParDefaut, style1, style2, style3);


        quitter.setOnAction(e-> Platform.exit());
        supprimer.setOnAction(e-> monde.supprimerSelection());
        renommer.setOnAction(new EcouteurRenommer(monde));
        effacer.setOnAction(e -> monde.effacerSelection());
        entree.setOnAction(e -> monde.definirCommeEntrees());
        sortie.setOnAction(e -> monde.definirCommeSorties());
        configurerActivite.setOnAction(new EcouteurParametreActivite(monde));
        configurerGuichet.setOnAction(new EcouteurParametreGuichet(monde));
        styleParDefaut.setOnAction(e-> monde.setStyle(0));
        style1.setOnAction(e-> monde.setStyle(1));
        style2.setOnAction(e-> monde.setStyle(2));
        style3.setOnAction(e-> monde.setStyle(3));

        this.getMenus().addAll(fichier, edition, menuMonde, parametre, style) ;

        monde.ajouterObservateur(this);

    }

    @Override
    public void reagir() {
        renommer.setDisable(!monde.uneSeuleEtapeEstSelectionnee());
        supprimer.setDisable(!monde.auMoinsUneEtapeEstSelectionnee() && !monde.auMoinsUnArcEstSelectionne());
        effacer.setDisable(!monde.auMoinsUneEtapeEstSelectionnee() && !monde.auMoinsUnArcEstSelectionne());
        entree.setDisable(!monde.auMoinsUneEtapeEstSelectionnee());
        sortie.setDisable(!monde.auMoinsUneEtapeEstSelectionnee());
        configurerActivite.setDisable(!monde.uneSeuleActiviteEstSelectionnee());
        configurerGuichet.setDisable(!monde.unSeulGuichetEstSelectionnee());
    }
}
