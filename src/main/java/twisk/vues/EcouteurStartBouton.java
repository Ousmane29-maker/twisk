package twisk.vues;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import twisk.exceptions.MondeException;
import twisk.mondeIG.MondeIG;
import twisk.outils.ThreadsManager;
import twisk.mondeIG.SimulationIG;

public class EcouteurStartBouton implements EventHandler<ActionEvent> {

    private final MondeIG mondeIG;
    private final SimulationIG simulationIG;

    /**
     * Constructeur de la class EcouteurBoutonStart
     * @param m Le monde
     */
    public EcouteurStartBouton(MondeIG m){
        this.mondeIG=m;
        this.simulationIG=new SimulationIG(mondeIG);
    }

    /**
     * L'action du bouton dans le monde
     * @param actionEvent
     */
    @Override
    public void handle(ActionEvent actionEvent) {
        if(!mondeIG.isRunning()) {
            try {
                this.simulationIG.simuler();
            } catch (MondeException me) {
                if (me.getMessage().equals("Pas d'entrée dans le monde")) {
                    me.alertEntree();
                } else if (me.getMessage().equals("Pas de sortie dans le monde")) {
                    me.alertSortie();
                } else if (me.getMessage().equals("ERREUR : Guichet non suivit d'une activite restreinte")) {
                    me.alertActiviteRestreinte();
                } else if (me.getMessage().equals("Etape non-accessible")) {
                    me.alertEtapeNonAccessible();
                } else if (me.getMessage().equals("Etape sans sortie")) {
                    me.alertEtapeSansSortie();
                } else if (me.getMessage().equals("Erreur : MondeIG a comme entrée une activité restreinte")) {
                    me.alertEntreEstRestreinte();
                }
            }
        }else{
            ThreadsManager.getInstance().detruireTout();
        }
    }
}

