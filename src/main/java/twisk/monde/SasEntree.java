package twisk.monde;


/**
 * Représente une étape d'entrée dans le monde de la simulation.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class SasEntree extends Activite{

    /**
     * Constructeur de la classe SasEntree.
     * Initialise une étape d'entrée avec un nom spécifique "entrée" et des temps d'attente de 2 et 1 respectivement.
     */
    public SasEntree() {
        super("entrée", 2,1); // (2,1) pour l'entree
    }

    /**
     * Génère le code C correspondant à ce SAS d'entrée pour la simulation.
     * Le code C inclut une opération d'entrée, puis la simulation de l'attente pour la prochaine étape.
     * @return Le code C généré pour ce SAS d'entrée.
     */
    public String toC(){
        StringBuilder str = new StringBuilder();
        str.append("entrer(").append(genererConstanteNumEtape()).append(");\n");
        str.append(super.toC());
        return str.toString();
    }

}
