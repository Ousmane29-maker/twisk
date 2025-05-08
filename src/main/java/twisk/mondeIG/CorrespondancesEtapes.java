package twisk.mondeIG;

import twisk.monde.Etape;

import java.util.HashMap;

public class CorrespondancesEtapes {
    private HashMap<EtapeIG, Etape> correspondances ;

    public CorrespondancesEtapes(){
        correspondances = new HashMap<>() ;
    }

    public void ajouter(EtapeIG etapeIG, Etape etape){
        correspondances.put(etapeIG, etape);
    }

    public Etape get(EtapeIG etapeIG){
        return correspondances.get(etapeIG);
    }
}
