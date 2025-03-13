import org.junit.Test;
import twisk.monde.*;
import twisk.outils.FabriqueNumero;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FabriqueNumeroTest {

    @Test
    public void testcptEtape(){
        FabriqueNumero fabriqueNumero = FabriqueNumero.getInstance();
        fabriqueNumero.reset();
        Etape etape1 = new Activite("acticite1", 9,2);
        Etape etape2 = new Activite("acticite2", 20,5);
        Etape etape3 = new Guichet("guichet1",12);
        Etape etape4 = new Guichet("guichet2", 7);
        assertEquals(0, etape1.getNumEtape());
        assertEquals(1, etape2.getNumEtape());
        assertEquals(2, etape3.getNumEtape());
        assertEquals(3, etape4.getNumEtape());
    }

    @Test
    public void testRestcptEtape(){
        FabriqueNumero fabriqueNumero = FabriqueNumero.getInstance();
        fabriqueNumero.reset();
        Etape etape1 = new Activite("acticite1", 9,2);
        Etape etape2 = new Activite("acticite2", 20,5);
        assertEquals(0, etape1.getNumEtape());
        assertEquals(1, etape2.getNumEtape());
        fabriqueNumero.reset();
        Etape etape3 = new Guichet("guichet1",12);
        Etape etape4 = new Guichet("guichet2", 7);
        assertEquals(0, etape3.getNumEtape());
        assertEquals(1, etape4.getNumEtape());



    }

    @Test
    public void testcptSemaphore(){
        FabriqueNumero fabriqueNumero = FabriqueNumero.getInstance();
        fabriqueNumero.reset();
        Guichet guichet1 = new Guichet("guichet1",12);
        Guichet guichet2 = new Guichet("guichet2", 7);
        Guichet guichet3 = new Guichet("guichet3",5);
        Guichet guichet4 = new Guichet("guichet4", 20);
        assertEquals(1,guichet1.getNumSemaphore());
        assertEquals(2,guichet2.getNumSemaphore());
        assertEquals(3,guichet3.getNumSemaphore());
        assertEquals(4,guichet4.getNumSemaphore());


    }

    @Test
    public void testResetSemaphore(){
        FabriqueNumero fabriqueNumero = FabriqueNumero.getInstance();
        fabriqueNumero.reset();
        Guichet guichet1 = new Guichet("guichet1",12);
        Guichet guichet2 = new Guichet("guichet2", 7);
        assertEquals(1,guichet1.getNumSemaphore());
        assertEquals(2,guichet2.getNumSemaphore());
        fabriqueNumero.reset();
        Guichet guichet3 = new Guichet("guichet3",5);
        Guichet guichet4 = new Guichet("guichet4", 20);
        assertEquals(1,guichet3.getNumSemaphore());
        assertEquals(2,guichet4.getNumSemaphore());

    }



}
