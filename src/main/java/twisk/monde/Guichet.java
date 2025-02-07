package twisk.monde;

import twisk.outils.FabriqueNumero;

public class Guichet extends Etape{
    private int nbJetons ;

    private int numSemaphore ;
    public Guichet(String nom) {
        super(nom);
    }

    public Guichet(String nom, int nb){
        super(nom);
        this.nbJetons = nb ;
        this.numSemaphore = FabriqueNumero.getInstance().getNumeroSemaphore();
    }

    public int getNbJetons() {

        return nbJetons;
    }

    public void setNbJetons(int nbJetons) {

        this.nbJetons = nbJetons;
    }

    @Override
    public boolean estUnGuichet() {
        return true ;
    }

    public String toString(){
        return super.toString()+"Nombre de jetons: " + nbJetons;
    }
}
