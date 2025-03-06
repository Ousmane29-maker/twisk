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

    @Override
    public String toC() {
        //guichet genere tout pour les deux etapes.
        // Passe la main au successeur de l'activite restreinte.
        StringBuilder str = new StringBuilder();
        str.append("P(ids,").append(numSemaphore).append(");\n") ; // P
        str.append("transfert("). //transfert guichet -> activiteRestreinte
                append(numEtape).append(",")
                .append(gestionnaireEtapes.getEtape(0).getNumEtape())
                .append(");\n");

        ActiviteRestreinte activiteRestreinte = (ActiviteRestreinte) gestionnaireEtapes.getEtape(0);
        str.append("delai(").
                append(activiteRestreinte.getTemps()).append(",").
                append(activiteRestreinte.getEcartTemps()).append(");\n");

        str.append("V(ids,").append(numSemaphore).append(");\n") ; // V

        str.append("transfert("). //transfert activiteRestreinte -> succActiviteRestreinte
                append(activiteRestreinte.getNumEtape()).append(",")
                .append(activiteRestreinte.gestionnaireEtapes.getEtape(0).getNumEtape())
                .append(");\n");

        str.append(activiteRestreinte.gestionnaireEtapes.getEtape(0).toC()) ; // la suite...
        return str.toString();
    }


}
