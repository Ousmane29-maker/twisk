package twisk.monde;


/**
 * Représente une activité restreinte dans le monde de la simulation.
 * Une activité restreinte est une spécialisation de l'activité classique, avec un nom, un temps de passage
 * et un écart de temps associés.
 * Elle hérite de la classe Activite et suit automatiquement un guichet.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class ActiviteRestreinte extends Activite{

    /**
     * Constructeur de l'activité restreinte.
     * Initialise le nom de l'activité et appelle le constructeur de la classe parente.
     * @param nom Le nom de l'activité restreinte.
     */
    public ActiviteRestreinte(String nom) {
        super(nom);
    }

    /**
     * Constructeur de l'activité restreinte avec des paramètres supplémentaires pour le temps et l'écart de temps.
     * @param nom Le nom de l'activité restreinte.
     * @param t Le temps que les clients vont passer dans cette activité.
     * @param e L'écart de temps associé à cette activité.
     */
    public ActiviteRestreinte(String nom, int t, int e) {
        super(nom, t, e);
    }

    @Override
    public String toC() {
        return genererToC_TransfertEtSuccesseurs() ;
    }

}
