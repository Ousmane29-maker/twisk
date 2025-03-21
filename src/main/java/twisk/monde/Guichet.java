package twisk.monde;

import twisk.outils.FabriqueNumero;

/**
 * Représente un guichet dans le monde de la simulation.
 * Un guichet est une étape spécifique qui gère des jetons.
 * Lorsqu'un client passe par un guichet, il prend un jeton, effectue une activité restreinte, puis libère le jeton après l'activité.
 * Le guichet utilise un sémaphore pour gérer les ressources et contrôler l'accès.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class Guichet extends Etape{

    /** Le nombre de jetons du guichet. */
    private int nbJetons;

    /** Le numéro du sémaphore associé à ce guichet. */
    private int numSemaphore;

    /**
     * Constructeur de la classe Guichet.
     * Initialise un guichet avec un nom et un nombre de jetons par défaut égal à 0.
     * @param nom Le nom du guichet.
     */
    public Guichet(String nom) {
        super(nom);
        nbJetons = 0;
    }

    /**
     * Constructeur de la classe Guichet.
     * Initialise un guichet avec un nom et un nombre de jetons spécifié.
     * Associe un sémaphore unique à ce guichet.
     * @param nom Le nom du guichet.
     * @param nb  Le nombre de jetons disponibles dans ce guichet.
     */
    public Guichet(String nom, int nb){
        super(nom);
        this.nbJetons = nb ;
        this.numSemaphore = FabriqueNumero.getInstance().getNumeroSemaphore();
    }


    /**
     * Obtient le nombre de jetons disponibles dans ce guichet.
     * @return Le nombre de jetons.
     */
    public int getNbJetons() {

        return nbJetons;
    }


    /**
     * Obtient le numéro du sémaphore associé à ce guichet.
     * @return Le numéro du sémaphore.
     */
    public int getNumSemaphore(){

        return numSemaphore;
    }

    /**
     * Modifie le nombre de jetons.
     * @param nbJetons Le nouveau nombre de jetons.
     */
    public void setNbJetons(int nbJetons) {

        this.nbJetons = nbJetons;
    }



    /**
     * Indique si cette étape est un guichet.
     * Vrai car c'est un Guichet
     * @return true.
     */

    @Override
    public boolean estUnGuichet() {
        return true ;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de ce guichet.
     * @return Une chaîne représentant ce guichet.
     */
    public String toString(){
        return nom + " (nbJ = "+nbJetons+") : " + super.toString();
    }


    /**
     * Génère le code C correspondant à ce guichet pour la simulation.
     * Le code C inclut les opérations de synchronisation (P et V sur le sémaphore),
     * le transfert entre étapes et l'attente pour l'activité restreinte associée au guichet.
     * @return Le code C généré pour ce guichet.
     */
    @Override
    public String toC() {
        //guichet genere tout pour les deux etapes.
        // Passe la main au successeur de l'activite restreinte.
        StringBuilder str = new StringBuilder();
        str.append("P(ids,").append(genererConstanteNumSemaphore()).append(");\n") ; // P
        str.append("transfert("). //transfert guichet -> activiteRestreinte
                append(genererConstanteNumEtape()).append(",")
                .append(gestionnaireEtapes.getEtape(0).genererConstanteNumEtape())
                .append(");\n");

        ActiviteRestreinte activiteRestreinte = (ActiviteRestreinte) gestionnaireEtapes.getEtape(0);
        str.append("delai(").
                append(activiteRestreinte.getTemps()).append(",").
                append(activiteRestreinte.getEcartTemps()).append(");\n");

        str.append("V(ids,").append(genererConstanteNumSemaphore()).append(");\n") ; // V

        str.append("transfert("). //transfert activiteRestreinte -> succActiviteRestreinte
                append(activiteRestreinte.genererConstanteNumEtape()).append(",")
                .append(activiteRestreinte.gestionnaireEtapes.getEtape(0).genererConstanteNumEtape())
                .append(");\n");

        str.append(activiteRestreinte.gestionnaireEtapes.getEtape(0).toC()) ; // la suite...
        return str.toString();
    }



    /**
     * Génère une constante pour le numéro de sémaphore associé à ce guichet.
     * La constante est construite en utilisant le nom de l'étape et le numéro du sémaphore.
     * @return La constante du numéro de sémaphore.
     */
    public String genererConstanteNumSemaphore(){
        return "SEM_"+genererConstanteNumEtape() ;
    }

}
