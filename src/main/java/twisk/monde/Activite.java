package twisk.monde;


/**
 * Représente une activité dans le monde de la simulation.
 * Une activité est une étape qui possède un temps que les clients vont passer dans cette activité
 * et un écart de temps associé..
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class Activite extends Etape{

    /** Le temps que les clients passent dans l'activité. */
    private int temps;

    /** L'écart de temps pour l'activité, permettant d'ajouter de la variabilité au temps de l'activité. */
    private int ecartTemps;

    /**
     * Constructeur de l'activité.
     * Initialise le nom de l'activité et appelle le constructeur de la classe parente.
     * @param nom Le nom de l'activité.
     */
    public Activite(String nom) {
        super(nom);
    }

    /**
     * Constructeur de l'activité avec des paramètres supplémentaires pour le temps et l'écart de temps.
     * @param nom Le nom de l'activité.
     * @param t Le temps pour faire cette activité.
     * @param e L'écart de temps associé à l'activité.
     */
    public Activite(String nom, int t, int e){
        super(nom);
        this.temps = t ;
        this.ecartTemps = e ;
    }

    /**
     * Récupère le temps pour faire cette activité.
     * @return Le temps.
     */
    public int getTemps() {

        return temps;
    }


    /**
     * Récupère l'écart de temps de l'activité.
     * @return L'écart de temps associé à l'activité.
     */
    public int getEcartTemps() {

        return ecartTemps;
    }


    /**
     * Modifie le temps que les clients vont passer dans l'activité.
     * @param temps Le nouveau temps que les clients vont passer dans l'activité.
     */
    public void setTemps(int temps) {

        this.temps = temps;
    }

    /**
     * Modifie l'écart de temps de l'activité.
     * @param ecartTemps Le nouvel écart de temps associé à l'activité.
     */
    public void setEcartTemps(int ecartTemps) {

        this.ecartTemps = ecartTemps;
    }


    /**
     * Indique si cette étape est une activité.
     * Cette méthode retourne 'true' car cette classe représente une activité.
     * @return true
     */
    public boolean estUneActivite(){
        return true ;
    }


    /**
     * Retourne une représentation sous forme de chaîne de l'activité.
     * @return La représentation textuelle de l'activité.
     */
    public String toString(){
        return  nom + " (t = "+temps+  ", e = "+ecartTemps +") : " + super.toString();
    }



    /**
     * Génère le code C correspondant à cette activité.
     * Le code C inclut le délai (temps et écart) et le transfert vers le successeur de l'activité.
     * @return Le code C généré pour cette activité.
     */
//    public String toC(){
//        StringBuilder sc = new StringBuilder();
//        sc.append("delai(").append(getTemps()).append(",").append(getEcartTemps()).append(");\n");
//        int i = 0;
//        if(nbSuccesseurs() > 1){
//            sc.append("switch (rand_int(").append(nbSuccesseurs()).append(")) {\n");
//            for (Etape succ : gestionnaireEtapes) {
//                sc.append("case " + i + ":\n");
//                sc.append("transfert(" + genererConstanteNumEtape() + ", " + succ.genererConstanteNumEtape() + ");\n");
//                sc.append(succ.toC());
//                sc.append("break;\n");
//                i++;
//            }
//            sc.append("}\n");
//
//        }
//        else {
//            sc.append("transfert(").
//                    append(genererConstanteNumEtape()).append(",")
//                    .append(gestionnaireEtapes.getEtape(0).genererConstanteNumEtape())
//                    .append(");\n");
//            sc.append(gestionnaireEtapes.getEtape(0).toC());
//
//        }
//
//        return sc.toString();
//
//    }

    public String toC() {
        StringBuilder sc = new StringBuilder();

        sc.append("delai(")
                .append(getTemps()).append(", ")
                .append(getEcartTemps()).append(");\n");

        sc.append(genererToC_TransfertEtSuccesseurs());

        return sc.toString();
    }

    protected String genererToC_TransfertEtSuccesseurs() {
        StringBuilder sc = new StringBuilder();
        int nbSucc = gestionnaireEtapes.nbEtapes();
        if (nbSucc > 1) {
            sc.append("switch (rand_int(").append(nbSucc).append(")) {\n");
            for (int i = 0; i < nbSucc; i++) {
                Etape succ = gestionnaireEtapes.getEtape(i);
                sc.append("case ").append(i).append(":\n");
                sc.append("transfert(")
                        .append(genererConstanteNumEtape()).append(", ")
                        .append(succ.genererConstanteNumEtape()).append(");\n");
                sc.append(succ.toC());
                sc.append("break;\n");
            }
            sc.append("}\n");
        } else if (nbSucc == 1) {
            Etape succ = gestionnaireEtapes.getEtape(0);
            sc.append("transfert(")
                    .append(genererConstanteNumEtape()).append(", ")
                    .append(succ.genererConstanteNumEtape()).append(");\n");
            sc.append(succ.toC());
        }

        return sc.toString();
    }


}
