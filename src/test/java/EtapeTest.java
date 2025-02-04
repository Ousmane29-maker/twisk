import org.junit.Test;
import twisk.monde.*;

import java.util.Iterator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EtapeTest {
    @Test
    public void testEstUneActivite(){
        Etape activite1 = new Activite("Activite1");
        Etape guichet1 = new Guichet("Guichet1");
        Etape entree = new SasEntree();
        Etape sortie = new SasEntree();
        Etape activiteRestreinte = new ActiviteRestreinte("AR") ;

        assertTrue(activite1.estUneActivite());
        assertTrue(entree.estUneActivite());
        assertTrue(sortie.estUneActivite());
        assertTrue(activiteRestreinte.estUneActivite());
        assertFalse(guichet1.estUneActivite());
    }

    @Test

    public void testEstUnGuichet(){
        Etape activite1 = new Activite("Activite1");
        Etape guichet1 = new Guichet("Guichet1");
        Etape entree = new SasEntree();
        assertFalse(activite1.estUnGuichet());
        assertTrue(guichet1.estUnGuichet());
        assertFalse(entree.estUnGuichet());


    }

    @Test
    public void testNbSuccesseur(){
        Etape activite = new Activite("Activite1");
        Etape activite2 = new Activite("Activite2") ;
        assertTrue(activite.nbSuccesseurs() == 0);
        activite.ajouterSuccesseur(activite2);
        assertTrue(activite.nbSuccesseurs() == 1);
        Etape guichet1 = new Guichet("Guichet1");
        Etape activiteRestreinte = new ActiviteRestreinte("AR") ;
        activite.ajouterSuccesseur(guichet1, activiteRestreinte);
        assertTrue(activite.nbSuccesseurs() == 3);

    }

    @Test
    public void testIterator(){
        Etape guichet = new Guichet("Guichet") ;
        Etape activite1 = new Activite("Activite1");
        Etape activite2 = new Activite("Activite2") ;
        Etape guichet2 = new Guichet("Guichet2") ;
        guichet.ajouterSuccesseur(activite1, activite2, guichet2);

        Iterator<Etape> iterator = guichet.iterator();
        assertTrue(iterator.hasNext());
        assertTrue(iterator.next().getNom().equals("Activite1"));
        assertTrue(iterator.hasNext());
        assertTrue(iterator.next().getNom().equals("Activite2"));
        assertTrue(iterator.hasNext());
        assertTrue(iterator.next().getNom().equals("Guichet2"));
        assertFalse(iterator.hasNext());
    }


}
