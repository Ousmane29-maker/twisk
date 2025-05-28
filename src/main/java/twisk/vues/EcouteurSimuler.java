package twisk.vues;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import twisk.exceptions.MondeException;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.SimulationIG;
import twisk.outils.ThreadsManager;

public class EcouteurSimuler implements EventHandler<ActionEvent> {
    MondeIG mondeIG;

    public EcouteurSimuler(MondeIG mondeIG) {
        this.mondeIG = mondeIG;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (mondeIG.isRunning()) {
            mondeIG.areterSimulation() ;
        } else {
            Task<Void> task = new Task<Void>() {
                @Override
                protected Void call() throws Exception {
                    SimulationIG simulationIG = new SimulationIG(mondeIG);
                    try {
                        simulationIG.simuler();
                    } catch (MondeException e) {
                        javafx.application.Platform.runLater(() ->
                                AlerteOutils.afficherAlerte("Monde Invalide", e.getMessage())
                        );
                    }
                    return null;
                }
            };
            ThreadsManager.getInstance().lancer(task);
        }
    }


}

