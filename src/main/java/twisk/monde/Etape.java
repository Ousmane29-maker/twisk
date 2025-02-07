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

   public String toString(){
        StringBuilder sc = new StringBuilder();
        sc.append("Etapes: ").append(nom);
        if(this.estUnGuichet()){
            sc.append("Activité");
        }
        else{
            sc.append("Guichet");
        }
        sc.append("Successeurs: ");
        Iterator<Etape> it = gestionnaireEtapes.iterator();
        while(it.hasNext()){
            sc.append(it.next().getNom()).append(" ");
        }
        return sc.toString();

   }

    public Iterator<Etape> iterator(){
       return gestionnaireEtapes.iterator();
    }



}
