package twisk.mondeIG;

public class ActiviteIG extends EtapeIG {

    private int temps;
    private int delai;

    public ActiviteIG(String nom, int larg, int haut) {
        super(nom, larg, haut);
        this.temps = 4; // par defaut
        this.delai = 2; // par defaut;

    }

    @Override
    protected void initialiserPointsDeControles() {
        super.initialiserPointsDeControles(); // gauche + droite
        pointDeControles.add(new PointDeControleIG(posX + largeur / 2, posY, this));           // haut
        pointDeControles.add(new PointDeControleIG(posX + largeur / 2, posY + hauteur, this)); // bas
    }

    @Override
    public void relocatePdcs() {
        super.relocatePdcs(); // met à jour droite + gauche
        // haut
        pointDeControles.get(2).setCoordonnee(posX + largeur / 2, posY);
        // bas
        pointDeControles.get(3).setCoordonnee(posX + largeur / 2, posY + hauteur);
    }
    public int getTemps() {
        return temps;
    }

    public int getDelai() {
        return delai;
    }

    @Override
    public String toString() {
        return nom+" : "+temps+" ± "+ delai+" temps" ;
    }

    public void setParametres(int temps, int ecart) {
        this.temps = temps;
        this.delai = ecart ;
    }

    @Override
    public boolean estUneActivite(){
        return true ;
    }

    public boolean estUneActiviteRestreinte(){
        for(EtapeIG etapeIG : predecesseurs){
            if(etapeIG.estUnGuichet()){
                return true ;
            }
        }
        return false ;
    }
}
