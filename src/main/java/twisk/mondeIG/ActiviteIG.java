package twisk.mondeIG;

public class ActiviteIG extends EtapeIG {

    private int temps;
    private int delai;

    public ActiviteIG(String nom, int larg, int haut) {
        super(nom, larg, haut);
        this.temps = 4; // par defaut
        this.delai = 2; // par defaut;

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
    public boolean estActivite(){
        return true ;
    }

    public boolean estActiviteRestreinte(){
        for(EtapeIG etapeIG : predecesseurs){
            if(etapeIG.estGuichet()){
                return true ;
            }
        }
        return false ;
    }
}
