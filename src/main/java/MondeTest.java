import org.junit.Test;
import twisk.monde.*;

import static org.junit.Assert.assertTrue;

public class MondeTest {
    @Test
    public void testACommeEntree(){
        Monde monde = new Monde() ;
        Etape activite_1 = new Activite("Act1");
        Etape guichet_1 = new Guichet("Gui1");
        Etape guichet_2 = new Guichet("Gui2");
        SasEntree entree = monde.getEntree();
        assertTrue(entree.nbSuccesseurs() == 0) ;
        monde.aCommeEntree(activite_1);

        assertTrue(entree.nbSuccesseurs() == 1) ;

        monde.aCommeEntree(guichet_1, guichet_2);
        assertTrue(entree.nbSuccesseurs() == 3) ;
    }

    @Test
    public void testACommeSortie(){
        Monde monde = new Monde() ;
        Etape activite_1 = new Activite("Act1");
        Etape guichet_1 = new Guichet("Gui1");
        Etape guichet_2 = new Guichet("Gui2");
        monde.ajouter(activite_1, guichet_1, guichet_2);
        assertTrue(activite_1.nbSuccesseurs() == 0) ;
        assertTrue(guichet_2.nbSuccesseurs() == 0) ;
        assertTrue(guichet_2.nbSuccesseurs() == 0) ;

        monde.aCommeSortie(activite_1);
        assertTrue(activite_1.nbSuccesseurs() == 1) ;


        monde.aCommeSortie(guichet_1, guichet_2);
        assertTrue(guichet_2.nbSuccesseurs() == 1) ;
        assertTrue(guichet_2.nbSuccesseurs() == 1) ;
    }

    @Test
    public void testNbEtapes(){
        Monde monde = new Monde() ;
        Etape activite_1 = new Activite("Act1");
        Etape guichet_1 = new Guichet("Gui1");
        Etape guichet_2 = new Guichet("Gui2");
        assertTrue(monde.nbEtapes() == 0);

        monde.ajouter(activite_1);
        assertTrue(monde.nbEtapes() == 1);

        monde.ajouter(guichet_1, guichet_2);
        assertTrue(monde.nbEtapes() == 3);

    }

    @Test
    public void testNbGuichets(){
        Monde monde = new Monde() ;
        Etape activite_1 = new Activite("Act1");
        Etape guichet_0 = new Guichet("Gui0");
        Etape guichet_1 = new Guichet("Gui1");
        Etape guichet_2 = new Guichet("Gui2");
        Etape activite_2 = new ActiviteRestreinte("Act2");
        assertTrue(monde.nbGuichets() == 0);

        monde.ajouter(guichet_0);
        assertTrue(monde.nbGuichets() == 1);

        monde.ajouter(activite_1, guichet_1, guichet_2, activite_2);
        assertTrue(monde.nbGuichets() == 3);

    }

    @Test
    public void testToString(){
        Monde monde = new Monde();
        Activite baladeZoo = new Activite("balade au Zoo", 10, 2);
        Guichet guichet = new Guichet("acces au toboggan", 2);
        Activite toboggan = new Activite("toboggan", 20, 5);
        monde.aCommeEntree(baladeZoo);
        monde.aCommeSortie(toboggan);
        baladeZoo.ajouterSuccesseur(guichet);
        guichet.ajouterSuccesseur(toboggan);
        System.out.println(monde.toString());

    }

}
