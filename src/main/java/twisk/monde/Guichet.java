package twisk.monde;

public class Guichet extends Etape{
    private int nbJetons ;
    public Guichet(String nom) {
        super(nom);
    }

    public Guichet(String nom, int nb){
        super(nom);
        this.nbJetons = nb ;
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
}
