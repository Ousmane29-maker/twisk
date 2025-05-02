import org.junit.jupiter.api.Test;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.*;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class MondeIGTest {

    @Test
    public void testAjouterMauvaiseType(){
        MondeIG mondeIG = new MondeIG();
        assertThrows(AssertionError.class, () -> mondeIG.ajouter("hello")) ;
        assertThrows(AssertionError.class, () -> mondeIG.ajouter("Activite")) ; // sans l'accent
        assertThrows(AssertionError.class, () -> mondeIG.ajouter("activité")) ; // la casse
        assertThrows(AssertionError.class, () -> mondeIG.ajouter("guichet")) ;
    }

    @Test
    public void testAjouterActivite(){
        MondeIG mondeIG = new MondeIG();
        assertTrue(mondeIG.getNbEtapes() == 1);
        assertTrue(mondeIG.getNbActivites() == 1);

        mondeIG.ajouter("Activité");
        assertTrue(mondeIG.getNbEtapes() == 2);
        assertTrue(mondeIG.getNbActivites() == 2);
        mondeIG.ajouter("Activité");
        mondeIG.ajouter("Activité");
        mondeIG.ajouter("Activité");
        assertTrue(mondeIG.getNbEtapes() == 5);
        assertTrue(mondeIG.getNbActivites() == 5);

    }

    @Test
    public void testAjouterGuichet(){
        MondeIG mondeIG = new MondeIG();
        assertTrue(mondeIG.getNbEtapes() == 1);
        assertTrue(mondeIG.getNbActivites() == 1);

        mondeIG.ajouter("Guichet");
        assertTrue(mondeIG.getNbEtapes() == 2);
        assertTrue(mondeIG.getNbActivites() == 1);
        mondeIG.ajouter("Guichet");
        mondeIG.ajouter("Guichet");
        mondeIG.ajouter("Guichet");
        assertTrue(mondeIG.getNbEtapes() == 5);
        assertTrue(mondeIG.getNbActivites() == 1);

    }

    @Test
    public void testIterator(){
        MondeIG mondeIG = new MondeIG();
        assertTrue(mondeIG.getNbEtapes() == 1);

        mondeIG.ajouter("Activité");
        mondeIG.ajouter("Activité");

        Iterator<EtapeIG> it = mondeIG.iterator();
        assertTrue(it.hasNext());
        it.next();

        assertTrue(it.hasNext());
        it.next();

        assertTrue(it.hasNext());
        it.next();

        assertFalse(it.hasNext());


    }

    @Test
    public void testAjouterArcsNull() {
        MondeIG mondeIG = new MondeIG();
        assertThrows(AssertionError.class, () -> mondeIG.ajouter(null, null)) ;
        assertThrows(AssertionError.class, () -> mondeIG.ajouter(null, new PointDeControleIG(5,20,new ActiviteIG("Act1", 100,40)))) ;
        assertThrows(AssertionError.class, () -> mondeIG.ajouter(new PointDeControleIG(5,20,new ActiviteIG("Act1", 100,40)), null)) ;
    }

    @Test
    public void testAjouterArcs() throws TwiskException {
        MondeIG mondeIG = new MondeIG();
        PointDeControleIG pdc1 = new PointDeControleIG(5,5,new ActiviteIG("Act1", 100, 50)) ;
        PointDeControleIG pdc2 = new PointDeControleIG(40,120,new ActiviteIG("Act2", 100, 50)) ;
        PointDeControleIG pdc3 = new PointDeControleIG(250,300,new ActiviteIG("Act3", 100, 50)) ;
        PointDeControleIG pdc4 = new PointDeControleIG(600,105,new ActiviteIG("Act4", 100, 50)) ;

        // Ajout de 4 points de controles
        mondeIG.ajouter(pdc1, pdc2);
        mondeIG.ajouter(pdc1, pdc3);
        mondeIG.ajouter(pdc1, pdc4);
        mondeIG.ajouter(pdc2, pdc3);

        Iterator<ArcIG> iterator = mondeIG.iteratorArc();

        iterator.next();
        assertTrue(iterator.hasNext()); //3

        iterator.next();
        assertTrue(iterator.hasNext()); //2

        iterator.next();
        assertTrue(iterator.hasNext()); //1

        iterator.next();
        assertFalse(iterator.hasNext()); // 0
    }

    @Test
    public void testArcValide() throws TwiskException {
        MondeIG monde = new MondeIG();
        monde.ajouter("Activité");
        monde.ajouter("Activité");
        EtapeIG etapes[] = new EtapeIG[3] ;
        Iterator<EtapeIG> it = monde.iterator();
        int i = 0;
        while(it.hasNext()){
            etapes[i] = it.next();
            i++ ;
        }

        monde.ajouter(etapes[0].getPdcGauche(), etapes[1].getPdcDroite());
        monde.ajouter(etapes[1].getPdcGauche(), etapes[2].getPdcDroite());
        assertTrue(monde.getNbArcs() == 2);

        assertThrows(TwiskException.class, () -> monde.ajouter(etapes[0].getPdcGauche(), etapes[0].getPdcGauche())); // mm PDC
        assertThrows(TwiskException.class, () -> monde.ajouter(etapes[0].getPdcGauche(), etapes[0].getPdcDroite())); // mm etape
        assertThrows(TwiskException.class, () -> monde.ajouter(etapes[1].getPdcGauche(), etapes[1].getPdcDroite())); // mm etape
        assertThrows(TwiskException.class, () -> monde.ajouter(etapes[0].getPdcGauche(), etapes[1].getPdcDroite())); // arc existant
        assertThrows(TwiskException.class, () -> monde.ajouter(etapes[0].getPdcDroite(), etapes[1].getPdcGauche())); // arc existant dans l'autre sens
        assertTrue(monde.getNbArcs() == 2); // tjrs 2 les arcs ajoutes dernierment ne sont pas valide.

        // une autre valide
        monde.ajouter(etapes[0].getPdcGauche(), etapes[2].getPdcDroite());
        assertTrue(monde.getNbArcs() == 3);



    }
}
