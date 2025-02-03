package twisk.monde;

import java.util.Iterator;

public abstract class Etape implements Iterable<Etape> {
    protected String nom ;
    protected GestionnaireEtapes genstionaireEtape;
    public Etape(String nom){

        this.nom = nom;

        this.genstionaireEtape = new GestionnaireEtapes();

    }

    public String getNom() {

        return nom;
    }

    public void ajouterSuccesseur(Etape e){

        genstionaireEtape.ajouter(e);

    }

    public int nbSuccesseurs(){

        return genstionaireEtape.nbEtapes();
    }

    public abstract boolean estUneActivite(){
        return false ;
    }

    public abstract boolean estUnGuichet(){
        return false ;
    }

    public Iterator<Etape> iterator(){
       return genstionaireEtape.iterator();
    }


}
