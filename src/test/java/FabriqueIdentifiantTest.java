import org.junit.jupiter.api.Test;
import twisk.outils.FabriqueIdentifiant;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FabriqueIdentifiantTest {

    @Test
    public void testGetIdentiantEtape(){
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        String idEtape0 = fabriqueIdentifiant.getIdentifiantEtape();
        assertTrue(idEtape0.equals("etape0"));

        String idEtape1 = fabriqueIdentifiant.getIdentifiantEtape();
        String idEtape2 = fabriqueIdentifiant.getIdentifiantEtape();
        String idEtape3 = fabriqueIdentifiant.getIdentifiantEtape();
        assertFalse(idEtape0.equals(idEtape1));
        assertFalse(idEtape0.equals(idEtape2));
        assertFalse(idEtape0.equals(idEtape3));
        assertFalse(idEtape1.equals(idEtape2));
        assertFalse(idEtape1.equals(idEtape3));
        assertFalse(idEtape2.equals(idEtape3));

    }

    @Test
    public void testGetNomActivite(){
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        String nomAct_0 = fabriqueIdentifiant.getNomActivite();
        assertTrue(nomAct_0.equals("Activité0"));

        String nomAct_1 = fabriqueIdentifiant.getNomActivite();
        String nomAct_2 = fabriqueIdentifiant.getNomActivite();
        String nomAct_3 = fabriqueIdentifiant.getNomActivite();
        assertFalse(nomAct_0.equals(nomAct_1));
        assertFalse(nomAct_0.equals(nomAct_2));
        assertFalse(nomAct_0.equals(nomAct_3));
        assertFalse(nomAct_1.equals(nomAct_2));
        assertFalse(nomAct_1.equals(nomAct_3));
        assertFalse(nomAct_2.equals(nomAct_3));

    }

    @Test
    public void testGetNomGuichet(){
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        String nomGui_0 = fabriqueIdentifiant.getNomGuichet();
        assertTrue(nomGui_0.equals("Guichet0"));

        String nomGui_1 = fabriqueIdentifiant.getNomActivite();
        String nomGui_2 = fabriqueIdentifiant.getNomActivite();
        String nomGui_3 = fabriqueIdentifiant.getNomActivite();
        assertFalse(nomGui_0.equals(nomGui_1));
        assertFalse(nomGui_0.equals(nomGui_2));
        assertFalse(nomGui_0.equals(nomGui_3));
        assertFalse(nomGui_1.equals(nomGui_2));
        assertFalse(nomGui_1.equals(nomGui_3));
        assertFalse(nomGui_2.equals(nomGui_3));

    }

    @Test
    public void testGetIdentifiantPointDeControle(){
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        String id_0 = fabriqueIdentifiant.getIdentifiantPointDeControle();
        assertTrue(id_0.equals("PDC0"));

        String id_1 = fabriqueIdentifiant.getIdentifiantPointDeControle();
        String id_2 = fabriqueIdentifiant.getIdentifiantPointDeControle();
        String id_3 = fabriqueIdentifiant.getIdentifiantPointDeControle();
        assertFalse(id_0.equals(id_1));
        assertFalse(id_0.equals(id_2));
        assertFalse(id_0.equals(id_3));
        assertFalse(id_1.equals(id_2));
        assertFalse(id_1.equals(id_3));
        assertFalse(id_2.equals(id_3));

    }


}
