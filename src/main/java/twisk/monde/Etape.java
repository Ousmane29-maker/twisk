package twisk.monde;

import twisk.outils.FabriqueNumero;

import java.util.Iterator;

public abstract class Etape implements Iterable<Etape> {
    protected String nom ;
    protected GestionnaireEtapes gestionnaireEtapes;
    protected int numEtape ;
    public Etape(String nom){

        this.nom = nom;
        this.gestionnaireEtapes = new GestionnaireEtapes();
        this.numEtape = FabriqueNumero.getInstance().getNumeroEtape();

    }

    public String getNom() {

        return nom;
    }


    public int getNumEtape(){

        return numEtape;
    }

    public void ajouterSuccesseur(Etape ... e){

        gestionnaireEtapes.ajouter(e);

    }


    public int nbSuccesseurs(){

        return gestionnaireEtapes.nbEtapes();
    }

    public  boolean estUneActivite(){
        return false ;
    }

    public boolean estUnGuichet(){
        return false ;
    }

    @Override
    public String toString() {
        StringBuilder sc = new StringBuilder();
        sc.append(nbSuccesseurs()).append(" successeur");
        if (nbSuccesseurs() > 1) {
            sc.append("s");
        }
        sc.append(" - ");
        for (Etape successeur : gestionnaireEtapes) {
            sc.append(successeur.getNom()).append(", ");
        }
        if(nbSuccesseurs() > 0){
            sc.deleteCharAt(sc.length() -2 ); //supprimer la derniere virgule
        }
        sc.append("\n") ;

        //

        return sc.toString();
    }


    public Iterator<Etape> iterator(){
       return gestionnaireEtapes.iterator();
    }

    public abstract String toC();






}
