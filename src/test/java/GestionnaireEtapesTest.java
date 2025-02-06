import org.junit.Test;
import twisk.monde.Activite;
import twisk.monde.Etape;
import twisk.monde.GestionnaireEtapes;
import twisk.monde.Guichet;

import java.util.Iterator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class GestionnaireEtapesTest {
    @Test
    public void testNbEtapes(){
        GestionnaireEtapes gestionnaireEtapes = new GestionnaireEtapes();
        assertTrue(gestionnaireEtapes.nbEtapes() == 0);
        gestionnaireEtapes.ajouter(new Activite("Act1"));
        assertTrue(gestionnaireEtapes.nbEtapes() == 1);
        gestionnaireEtapes.ajouter(new Activite("Act2"), new Guichet("guichet1"));
        assertTrue(gestionnaireEtapes.nbEtapes() == 3);
    }

    @Test
    public void testIterator(){
        GestionnaireEtapes gestionnaireEtapes = new GestionnaireEtapes() ;
        gestionnaireEtapes.ajouter(new Activite("Act2"), new Guichet("guichet1"));
        Iterator<Etape> iterator = gestionnaireEtapes.iterator() ;
        assertTrue(iterator.hasNext());
        assertTrue(iterator.next().getNom().equals("Act2"));
        assertTrue(iterator.next().getNom().equals("guichet1"));
        assertFalse(iterator.hasNext());
    }
}
