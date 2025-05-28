package twisk.mondeIG;

public class GuichetIG extends EtapeIG{
    private int nbJetons;

    public GuichetIG(String nom, int larg, int haut){
        super(nom, larg, haut);
        this.nbJetons = 3 ; // Un guichet a 3 jetons par defaut.

    }

    public int getNbJetons() {
        return nbJetons;
    }

    public void setNbJetons(int nbJetons) {
        this.nbJetons = nbJetons;
    }

    public boolean estUnGuichet() {
        return true ;
    }


    @Override
    public String toString() {
        return nom + " : " + nbJetons + " jetons" ;
    }

}
