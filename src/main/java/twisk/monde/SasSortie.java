package twisk.monde;

/**
 * Représente une étape de sortie dans le monde de la simulation.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class SasSortie extends Activite{

    /**
     * Constructeur de la classe SasSortie.
     * Initialise une étape de sortie avec le nom spécifique "sortie".
     * Cette étape ne nécessite pas de temps ou d'écart de temps particuliers, car elle marque simplement la fin du processus.
     */
    public SasSortie() {
        super("sortie");
    }


    /**
     * Génère le code C correspondant à ce SAS de sortie pour la simulation.
     * Cette méthode retourne une chaîne vide, car aucune opération n'est nécessaire pour la sortie d'un client.
     * @return Une chaîne vide, car il n'y a plus d'opérarion a realiser.
     */
    public String toC(){
        return "";
    }
}
