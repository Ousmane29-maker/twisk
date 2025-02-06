package twisk.monde;

import twisk.outils.FabriqueNumero;

import java.util.Iterator;

public abstract class Etape implements Iterable<Etape> {
    protected String nom ;
    protected GestionnaireEtapes lesEtapes;

    protected int numEtape ;
    public Etape(String nom){

        this.nom = nom;

        this.lesEtapes = new GestionnaireEtapes();
        this.numEtape = FabriqueNumero.getInstance().getNumeroEtape();

    }

    public String getNom() {

        return nom;
    }

    public void ajouterSuccesseur(Etape ... e){

        lesEtapes.ajouter(e);

    }

    public int nbSuccesseurs(){

        return lesEtapes.nbEtapes();
    }

    public  boolean estUneActivite(){
        return false ;
    }

    public boolean estUnGuichet(){
        return false ;
    }

    public Iterator<Etape> iterator(){
       return lesEtapes.iterator();
    }



}
