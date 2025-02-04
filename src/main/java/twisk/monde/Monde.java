package twisk.monde;

import java.util.Iterator;

public class Monde implements Iterable<Etape>{

    private GestionnaireEtapes lesEtapes;
    private SasEntree entree;
    private SasSortie sortie;

    public Monde(){

        this.lesEtapes = new GestionnaireEtapes();
        this.entree = new SasEntree();
        this.sortie = new SasSortie();
        ajouter(entree,sortie);

    }

    public void aCommeEntree(Etape...etapes){

        for(Etape etape: etapes){

            entree.ajouterSuccesseur(etape);
        }

    }

    public void aCommeSortie(Etape...etapes){

        for(Etape etape: etapes){

            sortie.ajouterSuccesseur(etape);
        }

    }

    public void ajouter(Etape...etapes){

        lesEtapes.ajouter(etapes);

    }

    public int nbEtapes(){

        return lesEtapes.nbEtapes();

    }

    public int nbGuichet(){

        int count = 0;
        for(Etape etape: lesEtapes){
            if(etape.estUnGuichet()){
                count++;
            }
        }
        return count;
    }



    public Iterator<Etape> iterator(){

        return lesEtapes.iterator();

    }
}
