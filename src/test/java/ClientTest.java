import org.junit.Test;
import twisk.monde.Activite;
import twisk.monde.Etape;
import twisk.monde.Guichet;
import twisk.simulation.Client;

import static org.junit.Assert.assertTrue;

public class ClientTest {

    @Test
    public void testAllerA(){
        Client client = new Client(2332) ;
        Client client2 = new Client(2333) ;
        Etape etape1 = new Activite("Activite1", 3,2) ;
        Etape etape2 =  new Guichet("Guichet2", 5);
        client.allerA(etape1, 1);
        client2.allerA(etape2, 5);
        assertTrue(client.getEtape().getNom().equals(etape1.getNom())) ;
        assertTrue(client.getRang() == 1);
        assertTrue(client2.getEtape().getNom().equals(etape2.getNom()));
        assertTrue(client2.getRang() == 5);

    }
}
