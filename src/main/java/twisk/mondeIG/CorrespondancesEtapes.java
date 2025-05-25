package twisk.mondeIG;

import twisk.monde.Etape;

import java.util.HashMap;
import java.util.Map;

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

    public EtapeIG get(Etape e){
        for (Map.Entry<EtapeIG, Etape> entry : this.correspondances.entrySet()) {
            if (entry.getValue().equals(e)) {
                return entry.getKey();
            }
        }
        return null; // Renvoie null si aucune correspondance n'est trouvée
    }
}
