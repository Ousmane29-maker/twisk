package twisk.monde;

import twisk.outils.FabriqueNumero;

public class Guichet extends Etape{
    private int nbJetons ;
    private int numSemaphore ;
    public Guichet(String nom) {
        super(nom);
        nbJetons = 0;
    }

    public Guichet(String nom, int nb){
        super(nom);
        this.nbJetons = nb ;
        this.numSemaphore = FabriqueNumero.getInstance().getNumeroSemaphore();
    }

    public int getNbJetons() {

        return nbJetons;
    }

    public int getNumSemaphore(){

        return numSemaphore;
    }

    public void setNbJetons(int nbJetons) {

        this.nbJetons = nbJetons;
    }

    @Override
    public boolean estUnGuichet() {
        return true ;
    }

    public String toString(){
        return nom + " (nbJ = "+nbJetons+") : " + super.toString();
    }




}
