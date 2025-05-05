import org.junit.Test;
import twisk.exceptions.MondeException;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.*;

import java.util.ArrayList;
import java.util.Iterator;

import static org.junit.Assert.assertThrows;

public class SimulationIGTest {

//    @Test
//    public void testVerifierGuichetSuiviParGuichet() throws TwiskException {
//        assertThrows(MondeException.class, () -> {
//            ArrayList<PointDeControleIG> pt = new ArrayList<>(2);
//            MondeIG mondeIG = new MondeIG();
//            mondeIG.ajouter("Guichet");
//            mondeIG.ajouter("Guichet");
//
//            Iterator<EtapeIG> it = mondeIG.iterator();
//            EtapeIG etapeIG;
//            while (it.hasNext()) {
//                etapeIG = it.next();
//                if (etapeIG.estGuichet()) {
//                    pt.add(etapeIG.getPdcDroite());
//                }
//            }
//
//            mondeIG.ajouter(pt.get(0), pt.get(1));
//
//            SimulationIG simulationIG = new SimulationIG(mondeIG);
//            simulationIG.verifierMondeIG(); // appel explicite
//        });
//    }
}
