package twisk.vues;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import twisk.exceptions.MondeException;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.SimulationIG;

public class EcouteurSimuler implements EventHandler<ActionEvent> {
    MondeIG mondeIG ;
    public EcouteurSimuler(MondeIG mondeIG) {
        this.mondeIG = mondeIG ;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        SimulationIG simulationIG = new SimulationIG(mondeIG) ;
        try {
            simulationIG.simuler();
        } catch (MondeException e) {
            AlerteOutils.afficherAlerte("Monde Invalide", e.getMessage());
        }
    }
}
