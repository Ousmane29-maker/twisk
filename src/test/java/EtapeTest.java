import org.junit.Test;
import twisk.monde.*;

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
        assertFalse(guichet1.estUnGuichet());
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
        assertTrue(activite.nbSucceseurs() == 0);
        activite.ajouterSuccesseur(activite2);
        assertTrue(activite.nbSucceseurs() == 1);
        Etape guichet1 = new Guichet("Guichet1");
        Etape activiteRestreinte = new ActiviteRestreinte("AR") ;
        assertTrue(activite.nbSucceseurs() == 3);

    }

}
