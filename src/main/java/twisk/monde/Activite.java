package twisk.monde;

public class Activite extends Etape{
    private int temps ;
    private int ecartTemps ;
    public Activite(String nom) {
        super(nom);
    }

    public Activite(String nom, int t, int e){
        //
        super(nom);
        this.temps = t ;
        this.ecartTemps = e ;
    }

    public int getTemps() {

        return temps;
    }

    public int getEcartTemps() {

        return ecartTemps;
    }

    public void setTemps(int temps) {

        this.temps = temps;
    }

    public void setEcartTemps(int ecartTemps) {

        this.ecartTemps = ecartTemps;
    }

    public boolean estUneActivite(){
        return true ;
    }

    public String toString(){
        return  nom + " (t = "+temps+  ", e = "+ecartTemps +") : " + super.toString();
    }

    public String toC(){

        StringBuilder sc = new StringBuilder();
        sc.append("delai(").append(getTemps()).append(",").append(getEcartTemps()).append(");\n");
        sc.append("transfert(").
                append(genererConstanteNumEtape()).append(",")
                .append(gestionnaireEtapes.getEtape(0).genererConstanteNumEtape())
                .append(");\n");
        sc.append(gestionnaireEtapes.getEtape(0).toC());

        return sc.toString();


    }

}
