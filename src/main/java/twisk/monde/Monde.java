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
    }

    public void aCommeEntree(Etape...etapes){

        for(Etape etape: etapes){

            entree.ajouterSuccesseur(etape);
            ajouter(etape);
        }

    }

    public void aCommeSortie(Etape...etapes){

        for(Etape etape: etapes){

            etape.ajouterSuccesseur(sortie);
            ajouter(etape);
        }

    }

    public void ajouter(Etape...etapes){

        lesEtapes.ajouter(etapes);

    }


    public int nbEtapes(){

        return lesEtapes.nbEtapes();

    }

    public int nbGuichets(){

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

    public SasEntree getEntree() {
        return entree ;
    }

    @Override
    public String toString() {
        StringBuilder sc = new StringBuilder();
        sc.append(entree.toString()).append("\n");
        sc.append(sortie.toString());
        for (Etape e : lesEtapes) {
            sc.append(e.toString()).append("\n");
        }

        return sc.toString();
    }

}
