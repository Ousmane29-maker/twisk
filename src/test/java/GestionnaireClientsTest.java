import org.junit.Test;
import twisk.monde.Activite;
import twisk.monde.Etape;
import twisk.simulation.GestionnaireClients;

import static org.junit.Assert.assertTrue;

public class GestionnaireClientsTest {

    @Test
    public void setClients(){
        GestionnaireClients gestionnaireClients = new GestionnaireClients() ;
        assertTrue(gestionnaireClients.getNombreClients() == 0);
        gestionnaireClients.setClients(3245, 3246, 3247, 3256);
        assertTrue(gestionnaireClients.getNombreClients() == 4);
    }

    @Test
    public void setAllerA(){
        GestionnaireClients gestionnaireClients = new GestionnaireClients() ;
        gestionnaireClients.setClients(3245, 3246, 3247, 3248);
        Etape etape2 = new Activite("Activite2", 3,2) ;
        Etape etape3 = new Activite("Activite3", 3,2) ;
        Etape etape4 = new Activite("Activite4", 3,2) ;
        Etape etape5 = new Activite("Activite5", 3,2) ;

        gestionnaireClients.allerA(3245, etape2, 3);
        gestionnaireClients.allerA(3246, etape3, 4);
        gestionnaireClients.allerA(3247, etape4, 1);
        gestionnaireClients.allerA(3248, etape5, 7);
        assertTrue(gestionnaireClients.getClient(3245).getRang() == 3);
        assertTrue(gestionnaireClients.getClient(3245).getEtape().getNom().equals("Activite2"));

        assertTrue(gestionnaireClients.getClient(3246).getRang() == 4);
        assertTrue(gestionnaireClients.getClient(3246).getEtape().getNom().equals("Activite3"));

        assertTrue(gestionnaireClients.getClient(3247).getRang() == 1);
        assertTrue(gestionnaireClients.getClient(3247).getEtape().getNom().equals("Activite4"));

        assertTrue(gestionnaireClients.getClient(3248).getRang() == 7);
        assertTrue(gestionnaireClients.getClient(3248).getEtape().getNom().equals("Activite5"));


    }

}
