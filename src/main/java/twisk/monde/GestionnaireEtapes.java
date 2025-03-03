package twisk.monde;

import java.util.ArrayList;
import java.util.Iterator;

public class GestionnaireEtapes implements Iterable<Etape>{
    ArrayList<Etape> etapes ;

    public GestionnaireEtapes(){
        etapes = new ArrayList<>();
    }

    public void ajouter(Etape ... etapes){
        for(Etape etape : etapes) this.etapes.add(etape);

    }
    public int nbEtapes(){
      return etapes.size() ;
    }

    public Etape getEtape(int numEtape){
        return etapes.get(numEtape);
    }
    @Override
    public Iterator<Etape> iterator() {
        return etapes.iterator() ;
    }
}
